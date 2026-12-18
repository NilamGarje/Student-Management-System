package com.a2z.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.a2z.bean.Student;
import com.a2z.db.DBConnection;

public class AddStudentDAO {
	
	public Integer addStudentData(Student stud) {
		Integer i = 0;
		
		try {
			Connection conn  = DBConnection.getConnection();
			
			PreparedStatement ps = conn.prepareStatement("INSERT INTO studentData VALUES(?,?,?,?)");
			ps.setInt(1, stud.getId());
			ps.setString(2, stud.getName());
			ps.setString(3,stud.getEmail());
			ps.setString(4, stud.getCourse());
			
			 i = ps.executeUpdate();
			
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return i;
		
	}

}
