package org.puneeth;

import java.util.ArrayList;

public class GradeManager {
    private ArrayList<Student> students = new ArrayList<>();

    //Add a new student

    public void addStudent(String name){
        for(Student student : students){
            if(student.getName().equalsIgnoreCase(name)){
                System.out.println("Student" +name + "already exists");
                return ;
            }
        }
        students.add(new Student(name));
        System.out.println("Student added : " + name);
    }

    //Add grade to a student
    public void addGrade(String name, double grade){
        Student student = findStudent(name);
        if(student != null){
            if(grade < 0 || grade > 100){
                System.out.println("Grade must be between 0 and 100");
                return;
            }
            student.addGrade(grade);
            System.out.println("Grade" + grade + " added to" + name);
        }

    }

    // view all students

    public void viewStudents(){
        if(students.isEmpty()){
            System.out.println("No student found");
            return;
        }
        System.out.print("\n====All students====");
        for(int i=0; i<students.size();i++){
            System.out.println((i+1) + "." + students.get(i).getName());
        }
    }

    //Display report for a single student
    public void displayStudentReport(String name){
        Student student = findStudent(name);
        if(student != null) {
            student.displayReport();
        }

    }

    //display the report of all student

    public void displayAllReport(){
        if(students.isEmpty()){
            System.out.println("No Student found");
            return;
        }

        System.out.println("\n======Full class Report=====");
        for(Student student : students){
            student.displayReport();
        }
    }

    //Find the top student

    public void displayTopStudent(){
        if(students.isEmpty()){
            System.out.println("No Student Found");
            return;
        }

        Student top = students.get(0);
        for(Student student : students){
            if(student.getAverage() > top.getAverage()){
                top = student;
            }
        }
        System.out.println("Top Student:" + top.getName());
        System.out.println("Average: " + top.getAverage());
    }

    //Helper to find student by name
    private Student findStudent(String name){
        for(Student student : students){
            if(student.getName().equalsIgnoreCase(name)){
                return student;
            }
        }
        System.out.println("Students not found:" + name);
        return null;
    }
}
