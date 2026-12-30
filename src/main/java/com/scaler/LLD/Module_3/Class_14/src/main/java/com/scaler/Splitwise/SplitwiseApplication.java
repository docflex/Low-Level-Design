package com.scaler.Splitwise;

import com.scaler.Splitwise.model.command.CommandExecutor;
import com.scaler.Splitwise.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@SpringBootApplication
@EnableJpaAuditing
@RequiredArgsConstructor
public class SplitwiseApplication implements CommandLineRunner {

    private static final List<String> DEMO = List.of(
            "register Asha 9810000001 secret1",
            "register Ravi 9810000002 secret2",
            "register Meera 9810000003 secret3",
            "register Kabir 9810000004 secret4",
            "u1 createGroup GoaTrip",
            "u1 addMember g1 u2",
            "u1 addMember g1 u3",
            "u2 addMember g1 u4",
            "u1 addMember g1 u4",
            "u1 addExpense g1 Hotel paid u1=8000 owed u1=2000 u2=2000 u3=2000 u4=2000",
            "u2 addExpense g1 Dinner paid u2=1500 u3=900 owed u1=600 u2=600 u3=600 u4=600",
            "u3 addExpense - Movie paid u3=600 owed u3=300 u4=300",
            "u1 addExpense g1 Cab paid u1=1000 owed u1=300 u2=300",
            "settleUp group 1",
            "settleUp group 1 chain",
            "settleUp user 4",
            "u4 balance",
            "u4 pay u1 2600 g1",
            "settleUp group 1",
            "settleUp group 7",
            "addExpense Dinner");

    private final CommandExecutor commandExecutor;
    private final UserRepository userRepository;

    public static void main(String[] args) {
        SpringApplication.run(SplitwiseApplication.class, args);
    }

    /**
     * With program arguments, runs them as one command, e.g.
     * "settleUp group 1". Without, on an empty database, runs the demo.
     */
    @Override
    public void run(String... args) {
        String input = Arrays.stream(args)
                .filter(a -> !a.startsWith("--"))
                .collect(Collectors.joining(" "));
        if (!input.isBlank()) {
            commandExecutor.executeCommand(input);
        } else if (userRepository.count() > 0) {
            System.out.println("Demo skipped: the database already has users. "
                    + "Pass a command as program arguments.");
        } else {
            System.out.println("Commands found by Spring:");
            commandExecutor.supportedCommandNames()
                    .forEach(name -> System.out.println("  " + name));
            DEMO.forEach(commandExecutor::executeCommand);
        }
    }
}
