package com.scaler.Splitwise.homework;

import com.scaler.Splitwise.model.Group;
import com.scaler.Splitwise.model.command.BaseCommand;
import com.scaler.Splitwise.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/** Input: u1 addMember g1 u2 -- only the group's admin may do this. */
@Component
@RequiredArgsConstructor
public class AddMemberCommand implements BaseCommand {
    private final GroupService groupService;

    @Override
    public boolean matches(String command) {
        String[] tokens = command.split(" ");
        return tokens.length > 1 && tokens[1].equalsIgnoreCase("addMember");
    }

    @Override
    public void execute(String command) {
        String[] tokens = command.split(" ");
        if (tokens.length != 4) {
            throw new IllegalArgumentException(
                    "usage: u<id> addMember g<id> u<id>");
        }
        Group group = groupService.addMember(Ids.user(tokens[0]),
                Ids.parse(tokens[2], 'g'), Ids.user(tokens[3]));
        System.out.println("  " + tokens[3] + " joined " + group.getName());
    }
}
