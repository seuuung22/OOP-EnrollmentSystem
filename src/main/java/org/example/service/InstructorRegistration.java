package org.example.service;

import org.example.model.Instructor;
import java.util.ArrayList;
import java.util.Scanner;

public class InstructorRegistration {
    private ArrayList<Instructor> instructorList = new ArrayList<>();
    Scanner scan = new Scanner(System.in);

    public void saveInstructor(Instructor instructor) {
        instructorList.add(instructor);
    }

    public void displayAllInstructor() {
        if (instructorList.isEmpty()) {
            System.out.println("No instructors found.");
        } else {
            for (Instructor i : instructorList) {
                System.out.println(i);
            }
        }
    }

    public void updateInstructor(Instructor instructor) {
        for (int i = 0; i < instructorList.size(); i++) {
            if (instructorList.get(i).getID() == instructor.getID()) {
                instructorList.set(i, instructor);
                break;
            }
        }
    }

    public String deleteInstructor(Instructor instructor) {
        for (int i = 0; i < instructorList.size(); i++) {
            if (instructorList.get(i).getID() == instructor.getID()) {
                instructorList.remove(i);
                return "Deleted Successfully";
            }
        }
        return "Error";
    }
}