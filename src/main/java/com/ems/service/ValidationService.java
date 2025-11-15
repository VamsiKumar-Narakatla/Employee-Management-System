package com.ems.service;

public class ValidationService {

    public boolean isValidName(String name) {
        return name != null && name.matches("[A-Za-z ]{2,50}");
    }

    public boolean isValidAge(String a) {
        try {
            int age = Integer.parseInt(a);
            return age >= 18 && age <= 65;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isValidSalary(String s) {
        try {
            double salary = Double.parseDouble(s);
            return salary > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isValidId(String id) {
        try {
            int empid = Integer.parseInt(id);
            return empid > 0;
        } catch (Exception e) {
            return false;
        }
    }
}
