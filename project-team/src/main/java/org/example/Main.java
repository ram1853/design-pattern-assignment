package org.example;

import org.example.common.entity.Employee;
import org.example.service.EmployeesNotification;
import org.example.service.PromotionEligibility;
import org.example.service.SeniorQAPromotionEligibility;
import org.example.service.TechLeadPromotionEligibility;
import org.example.service.impl.Developer;
import org.example.service.impl.SeniorQA;
import org.example.service.impl.TechLead;
import org.example.service.impl.Tester;

public class Main {
    static void main() {

        EmployeesNotification employeesNotification = new EmployeesNotification();

        Employee john = new Employee.Builder(new Developer(), employeesNotification)
                .name("John")
                .email("john@accenture.com")
                .city("Riga")
                .country("Latvia")
                .experience(2)
                .build();

        //Application received from John for TechLead Promotion
        PromotionEligibility techLeadPromotionEligibility = new TechLeadPromotionEligibility();
        if(techLeadPromotionEligibility.isEligible(john)) {
            john.promote(new TechLead());
            employeesNotification.notifyEmployees(john +" got promoted to Tech Lead");
        }else {
            System.out.println(john+ " not eligible for promotion");
        }

        Employee kris = new Employee.Builder(new Tester(), employeesNotification)
                .name("Kris")
                .email("kris@accenture.com")
                .city("Riga")
                .country("Latvia")
                .experience(11)
                .build();

        //Application received from Kris for SeniorQA Promotion
        PromotionEligibility seniorQAPromotionEligibility = new SeniorQAPromotionEligibility();
        if(seniorQAPromotionEligibility.isEligible(kris)){
            kris.promote(new SeniorQA());
            employeesNotification.notifyEmployees(kris+ " got promoted to Senior QA");
        }else {
            System.out.println(kris+ " not eligible for promotion");
        }
    }
}
