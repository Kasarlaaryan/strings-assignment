package com.java.stschool.assignments.project2;

import java.util.HashSet;

public class EmployeeService {
    HashSet<Employee> getEmployees(String[] employeesData) {
        HashSet<Employee> employeeHashSet = new HashSet<>();
        for (String empl : employeesData) {
            String[] details = empl.split(",");
            Employee employee = new Employee();
            employee.setId(details[0].trim());
            employee.setName(details[1].trim());
            employee.setDesignation(details[2].trim());
            employee.setSalary(Double.parseDouble(details[3].trim()));
            employee.setBonusPercentage(Float.parseFloat(details[4].trim()));
            employeeHashSet.add(employee);

        }

        System.out.println(employeesData);

        return employeeHashSet;

    }

    double calculateNetSalary(Employee employee) {

        double netSalary;
        netSalary = employee.getSalary() + ((employee.getSalary() * employee.getBonusPercentage()) / 100);
        return netSalary;

    }

    void displayEmployeeDetails(Employee employee) {
        System.out.println("==============================================================");
        System.out.println("Employee Id : " + employee.getId());
        System.out.println("Employee Name : " + employee.getName());
        System.out.println("Employee Salary : " + employee.getSalary());
        System.out.println("Employee Bouns Percentage : " + employee.getBonusPercentage());
        System.out.println("employee Net Pay : " + calculateNetSalary(employee));
        System.out.println("Employee Designitaion : " + employee.getDesignation());
        System.out.println("==============================================================");

    }


}
