package com.scaler.LLD.Module_3.Class_7.homework.concurrency;

import com.scaler.LLD.Module_3.Class_7.controller.TokenController;
import com.scaler.LLD.Module_3.Class_7.dto.request.IssueTicketRequestDTO;
import com.scaler.LLD.Module_3.Class_7.dto.response.IssueTicketResponseDTO;
import com.scaler.LLD.Module_3.Class_7.homework.concurrency.SpotAllocators.GlobalLock;
import com.scaler.LLD.Module_3.Class_7.homework.concurrency.SpotAllocators.NewLockPerCall;
import com.scaler.LLD.Module_3.Class_7.homework.concurrency.SpotAllocators.NoLock;
import com.scaler.LLD.Module_3.Class_7.homework.concurrency.SpotAllocators.PerSpotLock;
import com.scaler.LLD.Module_3.Class_7.homework.concurrency.SpotAllocators.PerVehicleTypeLock;
import com.scaler.LLD.Module_3.Class_7.homework.concurrency.SpotAllocators.SpotAllocator;
import com.scaler.LLD.Module_3.Class_7.model.Floor;
import com.scaler.LLD.Module_3.Class_7.model.Gate;
import com.scaler.LLD.Module_3.Class_7.model.Operator;
import com.scaler.LLD.Module_3.Class_7.model.ParkingSpot;
import com.scaler.LLD.Module_3.Class_7.model.Vehicle;
import com.scaler.LLD.Module_3.Class_7.model.enums.GateStatus;
import com.scaler.LLD.Module_3.Class_7.model.enums.GateType;
import com.scaler.LLD.Module_3.Class_7.model.enums.ParkingSpotStatus;
import com.scaler.LLD.Module_3.Class_7.model.enums.VehicleType;
import com.scaler.LLD.Module_3.Class_7.repository.GateRepository;
import com.scaler.LLD.Module_3.Class_7.repository.ParkingSpotRepository;
import com.scaler.LLD.Module_3.Class_7.repository.TokenRepository;
import com.scaler.LLD.Module_3.Class_7.repository.VehicleRepository;
import com.scaler.LLD.Module_3.Class_7.service.TokenService;
import com.scaler.LLD.Module_3.Class_7.strategy.slot.NearestSpotStrategy;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * Homework: a client that tests issueToken() with many threads -- several gates, all at once -- and
 * shows what each locking choice does when two gates want a spot at the same moment.
 */
public class ConcurrencyTest {
    private static final long PAUSE = 150;

    public static void main(String[] args) throws Exception {
        System.out.println("=== 1. The real TokenService (one shared lock): 20 cars at 4 gates, 5 spots ===");
        realServiceTest();

        System.out.println("\n=== 2. One free spot, two gates at the same moment ===");
        for (SpotAllocator a : List.of(new NoLock(oneCarSpot(), FitRule.EXACT, PAUSE),
                new NewLockPerCall(oneCarSpot(), FitRule.EXACT, PAUSE),
                new GlobalLock(oneCarSpot(), FitRule.EXACT, PAUSE))) {
            race(a, VehicleType.FOUR_WHEELER, VehicleType.FOUR_WHEELER);
        }

        System.out.println("\n=== 3. A bike and a car at the same moment (exact-type spots B1 and A1) ===");
        for (SpotAllocator a : List.of(new GlobalLock(bikeAndCarSpots(), FitRule.EXACT, PAUSE),
                new PerVehicleTypeLock(bikeAndCarSpots(), FitRule.EXACT, PAUSE))) {
            race(a, VehicleType.TWO_WHEELER, VehicleType.FOUR_WHEELER);
        }
        System.out.println("  same answers; the per-type locks let the bike and the car through at the same time");

        System.out.println("\n=== 4. A car spot also fits a bike: only A1 is free, a bike and a car arrive ===");
        for (SpotAllocator a : List.of(new PerVehicleTypeLock(oneCarSpot(), FitRule.BY_SIZE, PAUSE),
                new PerSpotLock(oneCarSpot(), FitRule.BY_SIZE, PAUSE),
                new GlobalLock(oneCarSpot(), FitRule.BY_SIZE, PAUSE))) {
            race(a, VehicleType.TWO_WHEELER, VehicleType.FOUR_WHEELER);
        }
        System.out.println("  the bike holds the TWO_WHEELER lock and the car the FOUR_WHEELER lock: different locks,");
        System.out.println("  same spot. Lock what is actually shared -- the spot -- and re-check it inside the lock.");
    }

    private static void realServiceTest() throws Exception {
        GateRepository gates = new GateRepository();
        VehicleRepository vehicles = new VehicleRepository();
        ParkingSpotRepository spotRepository = new ParkingSpotRepository();
        TokenRepository tokens = new TokenRepository();
        Operator operator = new Operator("Rehber", "rehber@parking.in", new Date(), new Date());
        for (int g = 1; g <= 4; g++) {
            gates.save(new Gate("E" + g, GateType.ENTRY, operator, GateStatus.OPEN));
        }
        Floor floor = new Floor();
        floor.setFloorName("Ground");
        for (int s = 1; s <= 5; s++) {
            spotRepository.save(new ParkingSpot("A" + s, VehicleType.FOUR_WHEELER, ParkingSpotStatus.EMPTY, floor));
        }
        TokenController controller = new TokenController(
                new TokenService(gates, vehicles, new NearestSpotStrategy(), spotRepository, tokens));

        ExecutorService pool = Executors.newFixedThreadPool(20);
        CountDownLatch start = new CountDownLatch(1);
        List<Future<IssueTicketResponseDTO>> results = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            String gate = "E" + (1 + i % 4);
            String number = String.format("KA01CC%04d", i);
            results.add(pool.submit(() -> {
                start.await();
                return controller.issueToken(new IssueTicketRequestDTO("Driver", number, VehicleType.FOUR_WHEELER, gate));
            }));
        }
        start.countDown();
        List<String> spots = new ArrayList<>();
        int refused = 0;
        for (Future<IssueTicketResponseDTO> f : results) {
            try {
                spots.add(f.get().getSpotNumber());
            } catch (Exception e) {
                refused++;
            }
        }
        pool.shutdown();
        Set<Integer> vehicleIds = new HashSet<>();
        for (Vehicle v : vehicles.findAll()) {
            vehicleIds.add(v.getId());
        }
        System.out.println("  tokens issued: " + spots.size() + " " + spots.stream().sorted().toList() + ", refused: " + refused
                + " (No Spots Found)");
        System.out.println("  spots handed out twice: " + (spots.size() - new HashSet<>(spots).size())
                + "; vehicle rows: " + vehicles.findAll().size() + " with " + vehicleIds.size() + " different ids");
    }

    private static void race(SpotAllocator allocator, VehicleType first, VehicleType second) throws Exception {
        CyclicBarrier barrier = new CyclicBarrier(2);
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try {
            long begin = System.nanoTime();
            Future<Optional<ParkingSpot>> a = pool.submit(gate(allocator, barrier, first));
            Future<Optional<ParkingSpot>> b = pool.submit(gate(allocator, barrier, second));
            String spotA = a.get().map(ParkingSpot::getSpotNumber).orElse("none");
            String spotB = b.get().map(ParkingSpot::getSpotNumber).orElse("none");
            long millis = (System.nanoTime() - begin) / 1_000_000;
            boolean clash = spotA.equals(spotB) && !spotA.equals("none");
            System.out.printf("  %-28s %s -> %-4s  %s -> %-4s  %4d ms  %s%n", allocator.name(), label(first), spotA,
                    label(second), spotB, millis, clash ? "<- SAME SPOT TWICE" : "ok");
        } finally {
            pool.shutdown();
        }
    }

    private static Callable<Optional<ParkingSpot>> gate(SpotAllocator allocator, CyclicBarrier barrier, VehicleType type) {
        return () -> {
            barrier.await();
            return allocator.allocate(type);
        };
    }

    private static String label(VehicleType type) {
        return type == VehicleType.TWO_WHEELER ? "bike" : "car ";
    }

    private static List<ParkingSpot> oneCarSpot() {
        return List.of(new ParkingSpot("A1", VehicleType.FOUR_WHEELER, ParkingSpotStatus.EMPTY, null));
    }

    private static List<ParkingSpot> bikeAndCarSpots() {
        return List.of(new ParkingSpot("B1", VehicleType.TWO_WHEELER, ParkingSpotStatus.EMPTY, null),
                new ParkingSpot("A1", VehicleType.FOUR_WHEELER, ParkingSpotStatus.EMPTY, null));
    }
}
