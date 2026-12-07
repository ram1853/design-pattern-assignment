package org.example.service.impl;

import org.example.service.Role;

public class Tester implements Role {

    @Override
    public String name() {
        return "Tester";
    }

    @Override
    public String description() {
        return "Performs manual testing, functional testing and generates reports";
    }

    @Override
    public void performTask() {
        System.out.println("Testing started!!");
    }
}
