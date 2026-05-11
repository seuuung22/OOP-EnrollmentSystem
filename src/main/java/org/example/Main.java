package org.example;
import java.util.*;


import org.example.model.Course;
import org.example.model.Student;
import org.example.service.CourseRegistration;
import org.example.service.StudentRegistration;

public class Main {
    public static void main(String[] args) {
        

        //**STUDENT REGISTRATION**

        StudentRegistration studentRegistration = new StudentRegistration();

        //SAVE STUDENT
        studentRegistration.addStudent(new Student(1, "John", "Infoman"));
        studentRegistration.addStudent(new Student(2, "Joenel Mendoze", "BSIT"));
        studentRegistration.addStudent(new Student(3, "John Ferrari", "BSIT"));

        //READ
        studentRegistration.displayAll();

        //UPDATE
        studentRegistration.updateStudent(new Student(1,"John Jay", "BSIT"));


        //DElETE
        studentRegistration.delete(new Student(1, "John Jay", "BSIT"));


        //**COURSE REGISTRATION**
        CourseRegistration courseRegistration = new CourseRegistration();

        //CREATE
        courseRegistration.saveCourse(new Course(1,"Inteprog", "BSIT"));

        //READ
        courseRegistration.displayAllCourse();

        //UPDATE
        courseRegistration.updateCourse(new Course(1, "Infoman", "BSIT"));

        //DELETE
        courseRegistration.deleteCourse(new Course(1, "Infoman", "BSIT"));





    }
}