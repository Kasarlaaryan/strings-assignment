package com.java.stschool.assignments.project3;

import com.java.stschool.assignments.project2.Employee;

import java.util.HashSet;
import java.util.Iterator;

public class Main {
    public static void main(String[] args) {
        String[] studentsData = {
                "stu-101,Amit,85,78,90",
                "stu-102,Priya,92,88,95",
                "stu-103,Rahul,70,65,75",
                "stu-104,Sneha,88,91,84",
                "stu-105,Kiran,60,72,68",
                "stu-106,Anjali,95,89,93",
                "stu-107,Arun,55,61,58",
                "stu-108,Pooja,76,80,79"
        };


        StudentService studentService = new StudentService();
        HashSet<Student> studentHashSet = studentService.getStudents(studentsData);

        Iterator<Student> iterator = studentHashSet.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
