package com.java.stschool.assignments.project3;

import com.java.stschool.assignments.project2.Employee;

import java.util.HashSet;

public class StudentService {
    HashSet<Student> getStudents(String[] studentsData){
        HashSet<Student> studentHashSet = new HashSet<>();
        for(String stu : studentsData){
            String[] studentData = stu.split(",");
            Student student = new Student();
            student.setId(studentData[0]);
            student.setName(studentData[1]);
            student.setSubject1Marks(Integer.parseInt(studentData[2]));
            student.setSubject2Marks(Integer.parseInt(studentData[3]));
            student.setSubject3Marks(Integer.parseInt(studentData[4]));
            studentHashSet.add(student);

        }

        return studentHashSet;
    }


    public  void displayProductDetials(Student student){
        System.out.println("Student Id " + student.getId());
        System.out.println("Student Name : " + student.getName());
        System.out.println("Subject 1 Marks :" + student.getSubject1Marks());
    }

}
