package com.Service;

import java.util.Scanner;

public class CMSController {

    boolean flag = true;
    Scanner sc = new Scanner(System.in);
    ServiceCMS service = new ServiceCMSImp1(); // Assuming ServiceCMSImp1 implements ServiceCMS

    public void start() {
        while (flag) {
            System.out.println("\n--- Course Management System Menu ---");
            System.out.println("1. Add Course");
            System.out.println("2. Display Course");
            System.out.println("3. Add Faculty");
            System.out.println("4. Display Faculty");
            System.out.println("5. Add Batch");
            System.out.println("6. Display Batch");
            System.out.println("7. Add Student");
            System.out.println("8. Display Student");
            System.out.println("9. Update Functions");
            System.out.println("10. Delete Functions");
            System.out.println("11. Exit Application");
            System.out.print("Enter your choice: ");

            int choice = getValidChoice();

            switch (choice) {
                case 1:
                    service.addCourse();
                    break;
                case 2:
                    service.displayCourse();
                    break;
                case 3:
                    service.addFaculty();
                    break;
                case 4:
                    service.displayFaculty();
                    break;
                case 5:
                    service.addBatch();
                    break;
                case 6:
                    service.displayBatch();
                    break;
                case 7:
                    service.addStudent();
                    break;
                case 8:
                    service.displayStudent();
                    break;
                case 9:
                    service.updateFunctions();
                    break;
                case 10:
                    service.deleteFunctions();
                    break;
                case 11:
                    flag = false;
                    System.out.println("Exiting application. Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private int getValidChoice() {
        while (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number:");
            sc.next();
        }
        return sc.nextInt();
    }

    public static void main(String[] args) {
        CMSController controller = new CMSController();
        controller.start(); // Start the CMS application
    }
}