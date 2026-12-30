/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cloud;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter;
import java.io.IOException;

public class Cloud {

    static Scanner input = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();
    static final String FILE_NAME = "students.txt";

    static class Student {
        int id;
        String name;
        String department;
        double gpa;

        Student(int id, String name, String department, double gpa) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.gpa = gpa;
        }
    }

    public static void main(String[] args) {
        loadStudents();

        while (true) {
            System.out.println("\n================================");
            System.out.println("     STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    saveStudents();
                    System.out.println("Application closed.");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    static int readInt() {
        while (!input.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            input.nextLine();
        }
        int value = input.nextInt();
        input.nextLine();
        return value;
    }

    static double readDouble() {
        while (!input.hasNextDouble()) {
            System.out.print("Enter a valid GPA: ");
            input.nextLine();
        }
        double value = input.nextDouble();
        input.nextLine();
        return value;
    }

    static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = readInt();

        if (findStudent(id) != null) {
            System.out.println("Student ID already exists.");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = input.nextLine();

        System.out.print("Enter Department: ");
        String department = input.nextLine();

        System.out.print("Enter GPA (0 - 4): ");
        double gpa = readDouble();

        if (gpa < 0 || gpa > 4) {
            System.out.println("GPA must be between 0 and 4.");
            return;
        }

        students.add(new Student(id, name, department, gpa));
        saveStudents();

        System.out.println("Student added successfully!");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            System.out.println("\nID: " + s.id);
            System.out.println("Name: " + s.name);
            System.out.println("Department: " + s.department);
            System.out.println("GPA: " + s.gpa);
        }
    }

    static void searchStudent() {
        System.out.print("Enter Student ID: ");
        int id = readInt();

        Student s = findStudent(id);

        if (s == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println("ID: " + s.id);
            System.out.println("Name: " + s.name);
            System.out.println("Department: " + s.department);
            System.out.println("GPA: " + s.gpa);
        }
    }

    static void updateStudent() {
        System.out.print("Enter Student ID: ");
        int id = readInt();

        Student s = findStudent(id);

        if (s == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("New Name: ");
        String name = input.nextLine();

        System.out.print("New Department: ");
        String department = input.nextLine();

        System.out.print("New GPA (0 - 4): ");
        double gpa = readDouble();

        if (gpa < 0 || gpa > 4) {
            System.out.println("Invalid GPA. Update cancelled.");
            return;
        }

        s.name = name;
        s.department = department;
        s.gpa = gpa;

        saveStudents();
        System.out.println("Student updated successfully!");
    }

    static void deleteStudent() {
        System.out.print("Enter Student ID: ");
        int id = readInt();

        Student s = findStudent(id);

        if (s == null) {
            System.out.println("Student not found.");
            return;
        }

        students.remove(s);
        saveStudents();

        System.out.println("Student deleted successfully!");
    }

    static Student findStudent(int id) {
        for (Student s : students) {
            if (s.id == id) {
                return s;
            }
        }
        return null;
    }

    static void saveStudents() {
        try (PrintWriter writer = new PrintWriter(FILE_NAME)) {
            for (Student s : students) {
                writer.println(
                    s.id + "|" + s.name + "|" +
                    s.department + "|" + s.gpa
                );
            }
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    static void loadStudents() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                String[] data = reader.nextLine().split("\\|", -1);

                if (data.length == 4) {
                    students.add(new Student(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        Double.parseDouble(data[3])
                    ));
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}
