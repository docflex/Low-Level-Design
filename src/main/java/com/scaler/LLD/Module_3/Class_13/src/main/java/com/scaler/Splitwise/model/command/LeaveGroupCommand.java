package com.scaler.Splitwise.model.command;

import com.scaler.Splitwise.model.Group;
import com.scaler.Splitwise.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/** Input: u3 leaveGroup g1. Added as one new class; nothing else changed. */
@Component
@RequiredArgsConstructor
public class LeaveGroupCommand implements BaseCommand {
    private final GroupService groupService;

    @Override
    public boolean matches(String input) {
        String[] tokens = input.split(" ");
        return tokens.length > 1 && tokens[1].equalsIgnoreCase("leaveGroup");
    }

    @Override
    public void execute(String input) {
        String[] tokens = input.split(" ");
        if (tokens.length != 3 || !tokens[0].startsWith("u")
                || !tokens[2].startsWith("g")) {
            throw new IllegalArgumentException(
                    "usage: u<userId> leaveGroup g<groupId>");
        }
        int userId = Integer.parseInt(tokens[0].substring(1));
        int groupId = Integer.parseInt(tokens[2].substring(1));
        Group group = groupService.leaveGroup(userId, groupId);
        System.out.println("  u" + userId + " left " + group.getName());
    }
}
