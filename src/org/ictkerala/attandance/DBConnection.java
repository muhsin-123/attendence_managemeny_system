package org.ictkerala.attandance;

import java.sql.*;

public class DBConnection {
	
	public static Connection getConnection() throws Exception {
	    Class.forName("com.mysql.cj.jdbc.Driver");
	    return DriverManager.getConnection(
	        "jdbc:mysql://localhost:3306/attendance_db", 
	        "root",                                       
	        "Anand@123"                               
	    );
	}

	
	public void markAttendance(int studentId, String status) throws Exception {
	    Connection conn = DBConnection.getConnection();
	    PreparedStatement stmt = conn.prepareStatement(
	        "INSERT INTO attendance (student_id, date, status) VALUES (?, CURDATE(), ?)");
	    stmt.setInt(1, studentId);
	    stmt.setString(2, status);
	    stmt.executeUpdate();
	    conn.close();
	}

} 