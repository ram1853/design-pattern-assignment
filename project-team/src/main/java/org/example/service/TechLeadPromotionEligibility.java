package org.example.service;

import org.example.common.entity.Employee;

public class TechLeadPromotionEligibility extends PromotionEligibility{

    @Override
    protected boolean experienceCheck(Employee employee) {
        return employee.getExperience() > 8;
    }
}
