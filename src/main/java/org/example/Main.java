package org

public class Main{
    public static void main(String[] args){
        Student student = new Student();
        student.setStudentID("000123");
        student.setStudentName("john Doe");
        student.setProgram("Information Technology");

        System.out.println("Student ID:" + student.getStudentID());
        System.out.println("Student Name:" + student.getStudentName());
        System.out.println("Program" + student.getProgram());

        Student student2 = new Student();
        student.setStudentID("000124");
        student.setStudentName("Jane Doe");
        student.setProgram("Information Technology");

        System.out.println("Student ID:" + student.getStudentID());
        System.out.println("StudentName:" + student.getStudentName());
        System.out.println("Program:" + student.getProgram());

        Course course = new Course( );
        System.out.println("Course ID: " + course.getCourseID());
        System.out.println("Course name: " + course.getCourseName());
        System.out.println("Program: " + course.getProgram());
    }
}