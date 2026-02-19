package com.java.stschool.assignments.project2;

import java.util.HashSet;
import java.util.Iterator;

public class Main {
    public static void main(String[] args) {
        String[] employeesData = {
                "emp-101,Ramesh,Software Engineer,65000,10",
                "emp-102,Suresh,Data Analyst,58000,8",
                "emp-103,Anitha,HR Manager,72000,12",
                "emp-104,Rahul,Java Developer,60000,9",
                "emp-105,Pooja,UI Designer,55000,7",
                "emp-106,Kiran,DevOps Engineer,70000,11",
                "emp-107,Sneha,QA Engineer,50000,6",
                "emp-108,Arjun,Product Manager,85000,15"
        };


        EmployeeService employeeService = new EmployeeService();
        HashSet<Employee> employeeHashSet = employeeService.getEmployees(employeesData);

        Iterator<Employee> newE = employeeHashSet.iterator();
        while (newE.hasNext()) {
            employeeService.displayEmployeeDetails(newE.next());

        }

    }

}
