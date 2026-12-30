package com.scaler.Splitwise.homework;

import com.scaler.Splitwise.model.Group;
import com.scaler.Splitwise.model.command.BaseCommand;
import com.scaler.Splitwise.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/** Input: u1 createGroup GoaTrip -- u1 becomes the admin. */
@Component
@RequiredArgsConstructor
public class CreateGroupCommand implements BaseCommand {
    private final GroupService groupService;

    @Override
    public boolean matches(String command) {
        String[] tokens = command.split(" ");
        return tokens.length > 1 && tokens[1].equalsIgnoreCase("createGroup");
    }

    @Override
    public void execute(String command) {
        String[] tokens = command.split(" ");
        if (tokens.length != 3) {
            throw new IllegalArgumentException(
                    "usage: u<id> createGroup <name>");
        }
        Group group = groupService.createGroup(Ids.user(tokens[0]), tokens[2]);
        System.out.println("  created g" + group.getId()
                + " " + group.getName());
    }
}
