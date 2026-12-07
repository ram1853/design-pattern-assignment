package org.example.service.impl;

import org.example.service.Role;

public class TechLead implements Role {

    @Override
    public String name() {
        return "TechLead";
    }

    @Override
    public String description() {
        return "Performs architectural decisions and suggests best practises";
    }

    @Override
    public void performTask() {
        System.out.println("Architecture design started!!");
    }
}
