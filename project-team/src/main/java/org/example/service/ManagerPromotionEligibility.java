package org.example.service;

import org.example.common.entity.Employee;

public class ManagerPromotionEligibility extends PromotionEligibility{
    @Override
    protected boolean experienceCheck(Employee employee) {
        return employee.getExperience() > 15;
    }
}
