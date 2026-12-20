package com.a2z.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.a2z.bean.Student;
import com.a2z.db.DBConnection;

public class DisplayAllStudentsDAO {
	
	private ArrayList<Student> students;
	
	public List<Student> showAllStudent() throws ClassNotFoundException, SQLException{
		Connection conn = DBConnection.getConnection();
		PreparedStatement ps = conn.prepareStatement("select* from studentData");
		
		ResultSet rs = ps.executeQuery();
		students = new ArrayList<Student>();
		while(rs.next()) {
			Student s = new Student();
			s.setId(rs.getInt(1));
			s.setName(rs.getString(2));
			s.setCourse(rs.getString(3));
			s.setEmail(rs.getString(4));
			students.add(s);
		}
		
		return students;
		
	}
}
