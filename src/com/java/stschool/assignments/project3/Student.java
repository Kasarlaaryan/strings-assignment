package com.java.stschool.assignments.project3;

import java.util.Objects;

public class Student {

    private  String id;
    private String name;
    private int subject1Marks;
    private int subject2Marks;
    private int subject3Marks;

    public Student() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSubject1Marks() {
        return subject1Marks;
    }

    public void setSubject1Marks(int subject1Marks) {
        this.subject1Marks = subject1Marks;
    }

    public int getSubject2Marks() {
        return subject2Marks;
    }

    public void setSubject2Marks(int subject2Marks) {
        this.subject2Marks = subject2Marks;
    }

    public int getSubject3Marks() {
        return subject3Marks;
    }

    public void setSubject3Marks(int subject3Marks) {
        this.subject3Marks = subject3Marks;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return subject1Marks == student.subject1Marks && subject2Marks == student.subject2Marks && subject3Marks == student.subject3Marks && Objects.equals(id, student.id) && Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, subject1Marks, subject2Marks, subject3Marks);
    }

    @Override
    public String toString() {
        return "Student{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", subject1Marks=" + subject1Marks +
                ", subject2Marks=" + subject2Marks +
                ", subject3Marks=" + subject3Marks +
                '}';
    }
}
