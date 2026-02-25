package org.puneeth;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GradeManager manager = new GradeManager();
        int choice;

        do {
            System.out.println("\n===== Student Grade Tracker =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Grade to Student");
            System.out.println("3. View All Students");
            System.out.println("4. View Student Report");
            System.out.println("5. View Full Class Report");
            System.out.println("6. View Top Student");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();
                    manager.addStudent(name);
                    break;
                case 2:
                    System.out.print("Enter student name: ");
                    String gradeName = scanner.nextLine();
                    System.out.print("Enter grade (0-100): ");
                    double grade = scanner.nextDouble();
                    manager.addGrade(gradeName, grade);
                    break;
                case 3:
                    manager.viewStudents();
                    break;
                case 4:
                    System.out.print("Enter student name: ");
                    String reportName = scanner.nextLine();
                    manager.displayStudentReport(reportName);
                    break;
                case 5:
                    manager.displayAllReport();
                    break;
                case 6:
                    manager.displayTopStudent();
                    break;
                case 0:
                    System.out.println("Goodbye! 👋");
                    break;
                default:
                    System.out.println("❌ Invalid option. Try again.");
            }
        } while (choice != 0);

        scanner.close();
    }
}