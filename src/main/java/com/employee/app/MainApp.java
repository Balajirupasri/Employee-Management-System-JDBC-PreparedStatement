package com.employee.app;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Insert Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch(choice) {

            case 1:
                InsertEmployee.insert();
                break;

            case 2:
                ViewEmployee.view();
                break;

            case 3:
                SearchEmployee.search();
                break;

            case 4:
                UpdateEmployee.update();
                break;

            case 5:
                DeleteEmployee.delete();
                break;

            case 6:
                System.exit(0);

            default:
                System.out.println("Invalid Choice");
            }
        }
    }
}