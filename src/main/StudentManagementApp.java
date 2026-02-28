package main;

import dao.*;
import model.Student;
import exception.InvalidStudentDataException;

import java.util.List;
import java.util.Scanner;

public class StudentManagementApp {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Runtime Polymorphism
        StudentDAO dao = new MySQLStudentDAO();
        // StudentDAO dao = new OracleStudentDAO();

        while (true) {

            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Update Student");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        Student s = getValidatedStudent();
                        dao.addStudent(s);
                        break;

                    case 2:
                        List<Student> list = dao.viewAllStudents();
                        for (Student stu : list) {
                            System.out.println(stu.getId() + " | "
                                    + stu.getName() + " | " 
                                    + stu.getEmail() + " | "
                                    + stu.getAge() + " | "
                                    + stu.getMobile());
                        }
                        break;

                    case 3:
                        System.out.println("Enter ID:");
                        int id = sc.nextInt();
                        dao.deleteStudent(id);
                        break;

                    case 4:
                        System.out.println("Enter ID:");
                        int uid = sc.nextInt();
                        Student us = getValidatedStudent();
                        us.setId(uid);
                        dao.updateStudent(us);
                        break;

                    case 5:
                        System.exit(0);
                }

            } catch (InvalidStudentDataException e) {
                System.out.println("Validation Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Database Error: " + e.getMessage());
            }
        }
    }

    // Validation Method
    private static Student getValidatedStudent() throws InvalidStudentDataException {

        sc.nextLine();

        System.out.println("Enter Name:");
        String name = sc.nextLine();
        if (name.isEmpty() || name.matches("\\d+")) {
            throw new InvalidStudentDataException("Name must not be empty or numeric.");
        }

        System.out.println("Enter Email:");
        String email = sc.nextLine();
        if (!email.contains("@")) {
            throw new InvalidStudentDataException("Email must contain @");
        }

        System.out.println("Enter Age:");
        int age = sc.nextInt();
        if (age <= 0) {
            throw new InvalidStudentDataException("Age must be positive.");
        }

        sc.nextLine();
        System.out.println("Enter Mobile:");
        String mobile = sc.nextLine();
        if (!mobile.matches("\\d{10}")) {
            throw new InvalidStudentDataException("Mobile must be 10 digits.");
        }

        return new Student(name, email, age, mobile);
    }
}
