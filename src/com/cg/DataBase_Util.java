package com.cg;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Establishing the database connection and creating database

public class DataBase_Util {
	private static final String url = "jdbc:mysql://localhost:3306/user_db";
	private static final String user = "root";
	private static final String paswd = "19A14Uw@hed";
	
	public static Connection getConnection() throws SQLException {
		Connection conn = DriverManager.getConnection(url, user, paswd);
		return conn;
	}
}
