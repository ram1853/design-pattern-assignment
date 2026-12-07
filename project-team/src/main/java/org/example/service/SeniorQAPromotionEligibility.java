package org.example.service;

import org.example.common.entity.Employee;

public class SeniorQAPromotionEligibility extends PromotionEligibility{

    @Override
    protected boolean experienceCheck(Employee employee) {
        return employee.getExperience() > 10;
    }
}
