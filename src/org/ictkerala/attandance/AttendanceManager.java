package org.ictkerala.attandance;

import java.sql.*;

public class AttendanceManager {

    public void markAttendance(int studentId, String status) throws Exception {
        Connection conn = DBConnection.getConnection();
        PreparedStatement stmt = conn.prepareStatement(
            "INSERT INTO attendance (student_id, date, status) VALUES (?, CURDATE(), ?)");
        stmt.setInt(1, studentId);
        stmt.setString(2, status);
        stmt.executeUpdate();
        conn.close();
    }

    public void generateMonthlyReport() throws Exception {
        Connection conn = DBConnection.getConnection();
        PreparedStatement stmt = conn.prepareStatement(
            "SELECT student_id, status, COUNT(*) AS days " +
            "FROM attendance " +
            "WHERE MONTH(date) = MONTH(CURDATE()) " +
            "AND YEAR(date) = YEAR(CURDATE()) " + 
            "GROUP BY student_id, status");

        ResultSet rs = stmt.executeQuery();

        System.out.println("📅 Monthly Attendance Report:");
        System.out.println("------------------------------");

        while (rs.next()) {
            int studentId = rs.getInt("student_id");
            String status = rs.getString("status");
            int count = rs.getInt("days");

            System.out.printf("Student ID: %d | %s: %d days%n", studentId, status, count);
        }

        conn.close();
    }

    public void calculatePercentage(int studentId) throws Exception {
        Connection conn = DBConnection.getConnection();

       
        PreparedStatement totalStmt = conn.prepareStatement(
            "SELECT COUNT(*) FROM attendance WHERE student_id = ?");
        totalStmt.setInt(1, studentId);
        ResultSet totalRS = totalStmt.executeQuery();
        totalRS.next();
        int totalDays = totalRS.getInt(1);

       
        PreparedStatement presentStmt = conn.prepareStatement(
            "SELECT COUNT(*) FROM attendance WHERE student_id = ? AND status = 'Present'");
        presentStmt.setInt(1, studentId);
        ResultSet presentRS = presentStmt.executeQuery();
        presentRS.next();
        int presentDays = presentRS.getInt(1);

        conn.close();

        if (totalDays == 0) {
            System.out.println("No attendance records found for Student ID: " + studentId);
        } else {
            double percentage = (presentDays * 100.0) / totalDays;
            System.out.printf("📊 Student ID %d | Present: %d/%d days | Attendance: %.2f%%%n",
                              studentId, presentDays, totalDays, percentage);
        }
   }
}
