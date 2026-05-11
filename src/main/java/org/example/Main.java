package org.example;

import java.util.*;
import org.example.model.Student;
import org.example.model.Instructor;
import org.example.service.StudentRegistration;
import org.example.service.InstructorRegistration;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        StudentRegistration studentRegistration = new StudentRegistration();
        InstructorRegistration instructorRegistration = new InstructorRegistration();

        boolean running = true;

        while (running) {
            System.out.println("\n=== MAIN REGISTRATION MENU ===");
            System.out.println("Access Student or Instructor Registration?");
            System.out.println("[0] Exit \n[1] Student \n[2] Instructor \n[3] Display All");
            System.out.print("Choice: ");

            if (!scan.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                scan.next();
                continue;
            }

            int menuChoice = scan.nextInt();

            switch (menuChoice) {
                case 1 -> {
                    boolean studentMenu = true;
                    while (studentMenu) {
                        System.out.println("\n=== STUDENT MENU ===");
                        System.out.println("[0] Go Back \n[1] Add Student \n[2] Display All \n[3] Update \n[4] Delete");
                        System.out.print("Choice: ");
                        int studentChoice = scan.nextInt();
                        scan.nextLine();

                        switch (studentChoice) {
                            case 1 -> {
                                System.out.print("Enter Student ID: ");
                                int id = scan.nextInt(); scan.nextLine();
                                System.out.print("Enter Student Name: ");
                                String name = scan.nextLine();
                                System.out.print("Enter Program: ");
                                String program = scan.nextLine();
                                studentRegistration.saveStudent(new Student(id, name, program));
                                System.out.println("Student saved!");
                            }
                            case 2 -> studentRegistration.displayAllStudent();
                            case 3 -> {
                                System.out.print("Enter ID to update: ");
                                int id = scan.nextInt(); scan.nextLine();
                                System.out.print("New Name: ");
                                String name = scan.nextLine();
                                System.out.print("New Program: ");
                                String program = scan.nextLine();
                                studentRegistration.updateStudent(new Student(id, name, program));
                            }
                            case 4 -> {
                                System.out.print("Enter ID to delete: ");
                                int id = scan.nextInt(); scan.nextLine();
                                studentRegistration.delete(new Student(id, "", ""));
                            }
                            case 0 -> studentMenu = false;
                            default -> System.out.println("Invalid Choice.");
                        }
                    }
                }
                case 2 -> {
                    boolean instructorMenu = true;
                    while (instructorMenu) {
                        System.out.println("\n=== INSTRUCTOR MENU ===");
                        System.out.println("[0] Go Back \n[1] Add Instructor \n[2] Display All \n[3] Update \n[4] Delete");
                        System.out.print("Choice: ");
                        int insChoice = scan.nextInt();
                        scan.nextLine();

                        switch (insChoice) {
                            case 1 -> {
                                System.out.print("ID: ");
                                int id = scan.nextInt(); scan.nextLine();
                                System.out.print("Name: ");
                                String name = scan.nextLine();
                                System.out.print("Course: ");
                                String course = scan.nextLine();
                                instructorRegistration.saveInstructor(new Instructor(id, name, course));
                            }
                            case 2 -> instructorRegistration.displayAllInstructor();
                            case 3 -> {
                                System.out.print("ID to update: ");
                                int id = scan.nextInt(); scan.nextLine();
                                System.out.print("New Name: ");
                                String name = scan.nextLine();
                                System.out.print("New Course: ");
                                String course = scan.nextLine();
                                instructorRegistration.updateInstructor(new Instructor(id, name, course));
                            }
                            case 4 -> {
                                System.out.print("ID to delete: ");
                                int id = scan.nextInt(); scan.nextLine();
                                instructorRegistration.deleteInstructor(new Instructor(id, "", ""));
                            }
                            case 0 -> instructorMenu = false;
                            default -> System.out.println("Invalid Choice.");
                        }
                    }
                }
                case 3 -> {
                    System.out.println("\n--- ALL DATA ---");
                    studentRegistration.displayAllStudent();
                    instructorRegistration.displayAllInstructor();
                }
                case 0 -> {
                    System.out.println("Exiting...");
                    running = false;
                }
                default -> System.out.println("Invalid Choice.");
            }
        }
        scan.close();
    }
}