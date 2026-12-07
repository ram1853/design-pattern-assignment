package org.example.service;

import org.example.common.entity.Employee;

import java.util.ArrayList;
import java.util.List;

//Observer Pattern (Behavioural)
public class EmployeesNotification {

    private List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee){
        employees.add(employee);
    }

    public void notifyEmployees(String message){
        for(Employee employee: employees){
            employee.receiveNotification(message);
        }
    }
}
