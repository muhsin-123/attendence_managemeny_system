package org.ictkerala.attandance;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AttendanceManager am = new AttendanceManager();

        while (true) {
            System.out.println("\n===== Attendance System =====");
            System.out.println("1. Mark Attendance");
            System.out.println("2. View Monthly Report");
            System.out.println("3. Check Attendance Percentage");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter Student ID: ");
                        int id = scanner.nextInt();
                        scanner.nextLine(); 
                        System.out.print("Enter status (Present/Absent): ");
                        String status = scanner.nextLine();
                        am.markAttendance(id, status);
                        System.out.println("✅ Attendance marked.");
                        break;

                    case 2:
                        am.generateMonthlyReport();
                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        int sid = scanner.nextInt();
                        am.calculatePercentage(sid);
                        break;

                    case 4:
                        System.out.println("👋 Goodbye!");
                        scanner.close();
                        return;

                    default:
                        System.out.println("❗ Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("⚠ Error: " + e.getMessage());
            }
        }
    }
}
