package org.example.service.impl;

import org.example.service.Role;

public class Developer implements Role {

    @Override
    public String name() {
        return "Developer";
    }

    @Override
    public String description() {
        return "Performs coding, unit testing and bug fixing";
    }

    @Override
    public void performTask() {
        System.out.println("Development started!!");
    }
}
