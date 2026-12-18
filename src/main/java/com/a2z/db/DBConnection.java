package com.a2z.db;
import static com.a2z.db.DBInfo.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	public static Connection getConnection() throws SQLException,ClassNotFoundException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		
		Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
		
		return conn;
		
	}
	
}
