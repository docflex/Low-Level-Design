package com.scaler.Splitwise.service;

import com.scaler.Splitwise.model.Group;
import com.scaler.Splitwise.model.User;
import com.scaler.Splitwise.repository.GroupRepository;
import com.scaler.Splitwise.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GroupService {
    private final GroupRepository groupRepository;
    private final UserRepository userRepository;

    /** The admin creates the group; the admin and the members join it. */
    @Transactional
    public Group createGroup(int adminId, String name,
                             List<Integer> memberIds) {
        User admin = findUser(adminId);
        Group group = new Group();
        group.setName(name);
        group.setAdmin(admin);
        groupRepository.save(group);
        join(admin, group);
        memberIds.forEach(id -> join(findUser(id), group));
        return group;
    }

    /** Membership lives in User.groups (the owning side): change that list. */
    @Transactional
    public Group leaveGroup(int userId, int groupId) {
        User user = findUser(userId);
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No group with id " + groupId));
        if (!user.getGroups().contains(group)) {
            throw new IllegalArgumentException(
                    user.getName() + " is not in " + group.getName());
        }
        if (group.getAdmin().getId() == userId) {
            throw new IllegalArgumentException(
                    "The admin can't leave " + group.getName());
        }
        user.getGroups().remove(group);
        group.getMembers().remove(user);
        return group;
    }

    private void join(User user, Group group) {
        if (!user.getGroups().contains(group)) {
            user.getGroups().add(group);
            group.getMembers().add(user);
        }
    }

    private User findUser(int userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No user with id " + userId));
    }
}
