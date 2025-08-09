package main;

import dao.StudentDAO;
import model.Student;

import java.util.List;
import java.util.Scanner;

public class StudentManagementApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO dao = new StudentDAO();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> listStudents();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> {
                    System.out.println("Exiting application.");
                    running = false;
                }
                default -> System.out.println("Invalid choice, try again.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=== Student Management System ===");
        System.out.println("1. Add student");
        System.out.println("2. List all students");
        System.out.println("3. Update a student");
        System.out.println("4. Delete a student");
        System.out.println("5. Exit");
    }

    private static void addStudent() {
        System.out.println("\n-- Add Student --");
        String name = readString("Enter name: ");
        int age = readInt("Enter age: ");
        String email = readString("Enter email: ");

        Student student = new Student(0, name, age, email);
        boolean success = dao.addStudent(student);
        System.out.println(success ? "Student added successfully." : "Failed to add student.");
    }

    private static void listStudents() {
        System.out.println("\n-- List of Students --");
        List<Student> students = dao.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student s : students) {
                System.out.printf("%d - %s - %d - %s%n", s.getId(), s.getName(), s.getAge(), s.getEmail());
            }
        }
    }

    private static void updateStudent() {
        System.out.println("\n-- Update Student --");
        int id = readInt("Enter student ID to update: ");
        Student student = dao.getStudentById(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        String name = readString("Enter new name (current: " + student.getName() + "): ");
        int age = readInt("Enter new age (current: " + student.getAge() + "): ");
        String email = readString("Enter new email (current: " + student.getEmail() + "): ");

        student.setName(name);
        student.setAge(age);
        student.setEmail(email);

        boolean updated = dao.updateStudent(student);
        System.out.println(updated ? "Student updated successfully." : "Update failed.");
    }

    private static void deleteStudent() {
        System.out.println("\n-- Delete Student --");
        int id = readInt("Enter student ID to delete: ");
        boolean deleted = dao.deleteStudent(id);
        System.out.println(deleted ? "Student deleted successfully." : "Delete failed.");
    }

    // Utility methods for input
    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, please try again.");
            }
        }
    }
}
