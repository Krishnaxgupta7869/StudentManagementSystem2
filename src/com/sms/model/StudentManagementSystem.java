package com.sms.model;

import java.util.Scanner;

public class StudentManagementSystem {
    private static final int MAX_STUDENTS = 100;
    private static Student[] students = new Student[MAX_STUDENTS];
    private static int count = 0;
    private static Scanner sc = new Scanner(System.in);

    public static void addStudent() {
        if (count >= MAX_STUDENTS) {
            System.out.println("Student limit reached!");
            return;
        }
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Roll No: ");
        int rollNo = sc.nextInt();
        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();
        sc.nextLine(); // clear buffer

        students[count++] = new Student(name, rollNo, marks);
        System.out.println("Student added successfully!");
    }

    public static void searchStudent() {
        System.out.print("Enter Roll No to search: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < count; i++) {
            if (students[i].getRollNo() == rollNo) {
                System.out.println("Student found:");
                students[i].display();
                return;
            }
        }
        System.out.println("Student not found!");
    }

    public static void updateMarks() {
        System.out.print("Enter Roll No to update marks: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < count; i++) {
            if (students[i].getRollNo() == rollNo) {
                System.out.print("Enter new Marks: ");
                int marks = sc.nextInt();
                sc.nextLine();
                students[i].setMarks(marks);
                System.out.println("Marks updated successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    public static void displayAll() {
        if (count == 0) {
            System.out.println("No students to display!");
            return;
        }
        System.out.println("\n--- Student List ---");
        for (int i = 0; i < count; i++) {
            students[i].display();
        }
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student by Roll No");
            System.out.println("3. Update Marks");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> searchStudent();
                case 3 -> updateMarks();
                case 4 -> displayAll();
                case 5 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }
}

