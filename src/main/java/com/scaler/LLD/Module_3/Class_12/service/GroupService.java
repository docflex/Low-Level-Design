package com.scaler.LLD.Module_3.Class_12.service;

import com.scaler.LLD.Module_3.Class_12.model.Group;
import com.scaler.LLD.Module_3.Class_12.model.User;

import java.util.ArrayList;
import java.util.List;

/** R4, R10: groups; the creator becomes the admin, the only one who changes members. */
public class GroupService {
    private final List<Group> groups = new ArrayList<>();

    public Group createGroup(User createdBy, String name, User... members) {
        Group group = new Group(groups.size() + 1, name, createdBy);
        for (User member : members) {
            group.addMember(createdBy, member);
        }
        groups.add(group);
        return group;
    }
}
