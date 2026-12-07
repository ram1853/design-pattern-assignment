package org.example.service;

import org.example.common.entity.Employee;

//Template pattern (behavioural)
public abstract class PromotionEligibility {

    public final boolean isEligible(Employee employee) {
        if(!locationCheck(employee)) return false;
        if(!emailCheck(employee)) return false;
        if(!experienceCheck(employee)) return false;
        return true;
    }

    private boolean locationCheck(Employee employee){
        return "Riga".equals(employee.getCity()) && "Latvia".equals(employee.getCountry());
    }

    private boolean emailCheck(Employee employee) {
        return employee != null &&
                employee.getEmail() != null &&
                employee.getEmail().endsWith("@accenture.com");
    }

    protected abstract boolean experienceCheck(Employee employee);
}
