package com.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ServiceCMSImp1 implements ServiceCMS {

    Scanner sc = new Scanner(System.in);

    List<Course> courseList = new ArrayList<>();
    List<Faculty> facultyList = new ArrayList<>();
    List<Batch> batchList = new ArrayList<>();
    List<Student> studentList = new ArrayList<>();

    @Override
    public void addCourse() {
        System.out.println("Enter number of courses to add:");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            Course c = new Course();
            System.out.print("Enter Course ID: ");
            c.setCid(sc.next());
            System.out.print("Enter Course Name: ");
            c.setCname(sc.next());
            courseList.add(c);
            System.out.println("Course added at index " + i);
        }

        System.out.println("Courses added successfully!");
    }

    @Override
    public void displayCourse() {
        System.out.println("Course Details:");
        for (Course course : courseList) {
            System.out.println(course);
            System.out.println("-------------------");
        }
    }

    @Override
    public void addFaculty() {
        System.out.println("Enter number of faculties to add:");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            Faculty f = new Faculty();
            System.out.print("Enter Faculty ID: ");
            f.setFid(sc.next());
            System.out.print("Enter Faculty Name: ");
            f.setFname(sc.next());

            // Display course options
            displayCourse();
            System.out.print("Enter Course ID to assign from above list: ");
            String cidInput = sc.next();

            // Assign course to faculty
            for (Course course : courseList) {
                if (course != null && cidInput.equals(course.getCid())) {
                    f.setCourse(course);
                    break;
                }
            }

            facultyList.add(f);
        }

        System.out.println("Faculties added successfully!");
    }

    @Override
    public void displayFaculty() {
        System.out.println("Faculty Details:");
        for (Faculty faculty : facultyList) {
            System.out.println(faculty);
            System.out.println("--------------------------");
        }
    }

    @Override
    public void addBatch() {
        System.out.println("Feature not implemented yet.");
    }

    @Override
    public void displayBatch() {
        System.out.println("Feature not implemented yet.");
    }

    @Override
    public void addStudent() {
        System.out.println("Feature not implemented yet.");
    }

    @Override
    public void displayStudent() {
        System.out.println("Feature not implemented yet.");
    }

    @Override
    public void updateFunctions() {
        System.out.println("Feature not implemented yet.");
    }

    @Override
    public void deleteFunctions() {
        System.out.println("Feature not implemented yet.");
    }
}
