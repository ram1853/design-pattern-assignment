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
        System.out.print("John's work before promotion: ");
        john.performTask();
        System.out.println();

        //Application received from John for TechLead Promotion
        PromotionEligibility techLeadPromotionEligibility = new TechLeadPromotionEligibility();
        if(techLeadPromotionEligibility.isEligible(john)) {
            john.promote(new TechLead());
            System.out.print("John's work after promotion: ");
            john.performTask();
            System.out.println();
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
        System.out.print("Kris's work before promotion: ");
        kris.performTask();
        System.out.println();

        //Application received from Kris for SeniorQA Promotion
        PromotionEligibility seniorQAPromotionEligibility = new SeniorQAPromotionEligibility();
        if(seniorQAPromotionEligibility.isEligible(kris)){
            kris.promote(new SeniorQA());
            System.out.print("Kris's work after promotion: ");
            kris.performTask();
            System.out.println();
            employeesNotification.notifyEmployees(kris+ " got promoted to Senior QA");
        }else {
            System.out.println(kris+ " not eligible for promotion");
        }
    }
}
