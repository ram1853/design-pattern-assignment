package org.example.common.entity;

import org.example.service.EmployeesNotification;
import org.example.service.Role;

//Builder design pattern (Creational)
public class Employee {

    private String name;
    private Integer age;
    private String gender;
    private String email;
    private String ssn;
    private String dob;
    private Integer experience;
    private String street;
    private String city;
    private String country;
    private String postalCode;
    private String contact;
    private String maritalStatus;
    private Role role;
    private EmployeesNotification employeesNotification;

    private Employee(Builder builder){
        this.name = builder.name;
        this.age = builder.age;
        this.gender = builder.gender;
        this.email = builder.email;
        this.ssn = builder.ssn;
        this.dob = builder.dob;
        this.experience = builder.experience;
        this.street = builder.street;
        this.city = builder.city;
        this.country = builder.country;
        this.postalCode = builder.postalCode;
        this.contact = builder.contact;
        this.maritalStatus = builder.maritalStatus;
        this.role = builder.role;
        this.employeesNotification = builder.employeesNotification;
    }

    public static class Builder {
        private String name;
        private Integer age;
        private String gender;
        private String email;
        private String ssn;
        private String dob;
        private Integer experience;
        private String street;
        private String city;
        private String country;
        private String postalCode;
        private String contact;
        private String maritalStatus;
        private Role role;
        private EmployeesNotification employeesNotification;

        public Builder(Role role, EmployeesNotification employeesNotification){
            this.role = role;
            this.employeesNotification = employeesNotification;
        }

        public Builder name(String name){
            this.name = name;
            return this;
        }

        public Builder age(Integer age){
            this.age = age;
            return this;
        }

        public Builder gender(String gender){
            this.gender = gender;
            return this;
        }

        public Builder email(String email){
            this.email = email;
            return this;
        }

        public Builder ssn(String ssn){
            this.ssn = ssn;
            return this;
        }

        public Builder dob(String dob){
            this.dob = dob;
            return this;
        }

        public Builder experience(Integer experience){
            this.experience = experience;
            return this;
        }

        public Builder street(String street){
            this.street = street;
            return this;
        }

        public Builder city(String city){
            this.city = city;
            return this;
        }

        public Builder country(String country){
            this.country = country;
            return this;
        }

        public Builder postalCode(String postalCode){
            this.postalCode = postalCode;
            return this;
        }

        public Builder contact(String contact){
            this.contact = contact;
            return this;
        }

        public Builder maritalStatus(String maritalStatus){
            this.maritalStatus = maritalStatus;
            return this;
        }

        public Employee build(){
            Employee employee = new Employee(this);
            employeesNotification.addEmployee(employee);
            return employee;
        }
    }

    //Strategy pattern (Behavioural)
    public void promote(Role role){
        this.role = role;
    }

    public String getDescription(){
        return role.description();
    }

    //Facade pattern (Structural)
    public void performTask(){
        role.performTask();
    }

    public String getName() {
        return name;
    }

    public Integer getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getEmail() {
        return email;
    }

    public String getSsn() {
        return ssn;
    }

    public String getDob() {
        return dob;
    }

    public Integer getExperience() {
        return experience;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getCountry() {
        return country;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public String getContact() {
        return contact;
    }

    public String getMaritalStatus() {
        return maritalStatus;
    }

    public Role getRole() {
        return role;
    }

    public void receiveNotification(String message){
        System.out.println("Message: <<<"+message+">>> received by "+name);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", role='" + role.name() + '\'' +
                '}';
    }
}
