package com.scaler.Splitwise;

import com.scaler.Splitwise.model.Group;
import com.scaler.Splitwise.model.command.CommandExecutor;
import com.scaler.Splitwise.repository.UserRepository;
import com.scaler.Splitwise.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@SpringBootApplication
@RequiredArgsConstructor
public class SplitwiseApplication implements CommandLineRunner {
    private final CommandExecutor commandExecutor;
    private final UserRepository userRepository;
    private final GroupService groupService;

    public static void main(String[] args) {
        SpringApplication.run(SplitwiseApplication.class, args);
    }

    /**
     * With program arguments, runs them as one command, e.g. "register Asha 9810000009 secret".
     * Without, on an empty database, runs a short demo of the commands.
     */
    @Override
    public void run(String... args) {
        String input = Arrays.stream(args).filter(a -> !a.startsWith("--")).collect(Collectors.joining(" "));
        if (!input.isBlank()) {
            commandExecutor.executeCommand(input);
        } else if (userRepository.count() > 0) {
            System.out.println("Demo skipped: the database already has users. Pass a command as program arguments.");
        } else {
            runDemo();
        }
    }

    private void runDemo() {
        System.out.println("Supported commands: " + commandExecutor.supportedCommandNames());
        commandExecutor.executeCommand("register Rehber 9810000001 secret1");
        commandExecutor.executeCommand("register Varun 9810000002 secret2");
        commandExecutor.executeCommand("register Chirag 9810000003 secret3");
        commandExecutor.executeCommand("register Copycat 9810000001 secret4");
        commandExecutor.executeCommand("register Asha");

        int rehber = idOf("9810000001");
        int varun = idOf("9810000002");
        int chirag = idOf("9810000003");
        Group goa = groupService.createGroup(rehber, "Goa Trip", List.of(varun, chirag));
        System.out.println("(set-up, no command for it yet) u" + rehber + " created g" + goa.getId()
                + " Goa Trip with u" + varun + " and u" + chirag);

        commandExecutor.executeCommand("u" + chirag + " leaveGroup g" + goa.getId());
        commandExecutor.executeCommand("u" + chirag + " leaveGroup g" + goa.getId());
        commandExecutor.executeCommand("u" + rehber + " leaveGroup g" + goa.getId());
        commandExecutor.executeCommand("settleUp group g" + goa.getId());
    }

    private int idOf(String phoneNumber) {
        return userRepository.findByPhoneNumber(phoneNumber).orElseThrow().getId();
    }
}
