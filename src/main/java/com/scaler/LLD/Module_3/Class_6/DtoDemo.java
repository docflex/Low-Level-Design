package com.scaler.LLD.Module_3.Class_6;

import com.scaler.LLD.Module_3.Class_6.dto.request.VehicleRequestDTO;
import com.scaler.LLD.Module_3.Class_6.model.BaseEntity;
import com.scaler.LLD.Module_3.Class_6.model.Token;
import com.scaler.LLD.Module_3.Class_6.model.Vehicle;
import com.scaler.LLD.Module_3.Class_6.model.enums.VehicleType;
import com.scaler.LLD.Module_3.Class_6.util.NaiveJson;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * Why a controller takes and returns DTOs, not entities: entities carry server-owned fields a client
 * must not set, internal data a client must not see, and links that can loop.
 */
public class DtoDemo {
    /** What a response for an issued token could contain -- illustration only. */
    record TokenResponse(String tokenNumber, String spotNumber, String floorNumber, LocalDateTime entryTime) {
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Vehicle has " + (Vehicle.class.getDeclaredFields().length
                + BaseEntity.class.getDeclaredFields().length) + " fields; the client knows 3 of them ===");
        VehicleRequestDTO request = new VehicleRequestDTO("Asha", "KA-01-1111", VehicleType.FOUR_WHEELER);
        System.out.println("  client sends: ownerName, vehicleNumber, vehicleType -> " + request.getOwnerName() + ", "
                + request.getVehicleNumber() + ", " + request.getVehicleType());
        Vehicle vehicle = SampleLot.created(new Vehicle(), 7, "gate-E1", SampleLot.at(10, 15));
        vehicle.setOwnerName(request.getOwnerName());
        vehicle.setVehicleNumber(request.getVehicleNumber());
        vehicle.setVehicleType(request.getVehicleType());
        System.out.println("  server fills in: id " + vehicle.getId() + ", createdAt " + vehicle.getCreatedAt().toLocalTime()
                + ", createdBy " + vehicle.getCreatedBy());

        System.out.println("\n=== 2. With the entity as the input, a client can set server-owned fields ===");
        Vehicle posted = new Vehicle();
        posted.setId(1);
        posted.setCreatedAt(LocalDateTime.of(2030, 1, 1, 0, 0));
        posted.setOwnerName("Mallory");
        posted.setVehicleNumber("KA-99-9999");
        posted.setVehicleType(VehicleType.FOUR_WHEELER);
        System.out.println("  a client sends id " + posted.getId() + " and createdAt " + posted.getCreatedAt().toLocalDate()
                + ": saved as-is, it would overwrite vehicle 1 and fake its history");
        System.out.println("  VehicleRequestDTO has no id or createdAt -- there is nothing to send, so nothing to check");

        System.out.println("\n=== 3. With the entity as the output, internal data leaks ===");
        SampleLot s = new SampleLot();
        Token token = s.token;
        String json = NaiveJson.write(token, Set.of("ParkingSpot.floor", "Floor.spots"));
        int at = json.indexOf("\"email\"");
        int valueEnd = json.indexOf('"', json.indexOf(":\"", at) + 2);
        System.out.println("  JSON of the Token entity is " + json.length() + " characters and contains "
                + json.substring(at, valueEnd + 1));
        System.out.println("  (the operator's work email, reached through entryGate -> operator)");
        TokenResponse response = new TokenResponse(token.getTokenNumber(), token.getAssignedSpot().getSpotNumber(),
                token.getParkingFloor().getFloorNumber(), token.getEntryTime());
        System.out.println("  a response DTO sends only what the driver needs: " + response);

        System.out.println("\n=== 4. The contract stays put when the entity changes ===");
        System.out.println("  add a field to Vehicle tomorrow (say, colour): VehicleRequestDTO doesn't change, so");
        System.out.println("  no client sending it has to change either");
    }
}
