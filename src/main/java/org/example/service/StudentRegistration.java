package org.example.service;

import java.util.*;
import org.example.model.Student;

public class StudentRegistration {
    private ArrayList<Student> studentList = new ArrayList<>();
    Scanner scan = new Scanner(System.in);

    public void saveStudent(Student student) {
        studentList.add(student);
    }

    public void displayAllStudent() {
        if (studentList.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student s : studentList) {
                System.out.println(s);
            }
        }
    }

    public void updateStudent(Student student) {
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getID() == student.getID()) {
                studentList.set(i, student);
                break;
            }
        }
    }

    public String delete(Student student) {
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getID() == student.getID()) {
                studentList.remove(i);
                return "Deleted Successfully";
            }
        }
        return "Error";
    }
}