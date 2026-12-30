package com.scaler.Splitwise.service;

import com.scaler.Splitwise.model.Group;
import com.scaler.Splitwise.model.User;
import com.scaler.Splitwise.repository.GroupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GroupService {
    private final GroupRepository groupRepository;
    private final UserService userService;

    /** The creator becomes the admin and the first member. */
    @Transactional
    public Group createGroup(int adminId, String name) {
        User admin = userService.findUser(adminId);
        Group group = new Group();
        group.setName(name);
        group.setAdmin(admin);
        groupRepository.save(group);
        admin.getGroups().add(group);
        group.getMembers().add(admin);
        return group;
    }

    /** Only the admin adds members; User.groups is the owning side. */
    @Transactional
    public Group addMember(int requestedById, int groupId, int userId) {
        Group group = findGroup(groupId);
        if (group.getAdmin().getId() != requestedById) {
            throw new IllegalArgumentException(
                    "Only the admin can add members to " + group.getName());
        }
        User user = userService.findUser(userId);
        if (user.getGroups().contains(group)) {
            throw new IllegalArgumentException(
                    user.getName() + " is already in " + group.getName());
        }
        user.getGroups().add(group);
        group.getMembers().add(user);
        return group;
    }

    public Group findGroup(int groupId) {
        return groupRepository.findById(groupId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No group with id " + groupId));
    }
}
