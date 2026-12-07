package org.example.service.impl;

import org.example.service.Role;

public class Manager implements Role {

    @Override
    public String name() {
        return "Manager";
    }

    @Override
    public String description() {
        return "Handles the overall business tasks related to the project and ensures delivery on time";
    }

    @Override
    public void performTask() {
        System.out.println("Project bootstrapped!!");
    }
}
