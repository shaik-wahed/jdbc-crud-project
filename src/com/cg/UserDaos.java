package com.cg;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDaos {

	// Insert User Method
	public void insertUser(int id, String name, String email) throws SQLException {
		Connection conn = DataBase_Util.getConnection();
		String sql = "INSERT INTO USER (ID, NAME, EMAIL) VALUES(?,?,?)";
		PreparedStatement pStatement = conn.prepareStatement(sql);
		pStatement.setInt(1, id);
		pStatement.setString(2, name);
		pStatement.setString(3, email);
		int rows = pStatement.executeUpdate();
		System.out.println("No of rows inserted is:" + rows);
	}

	// User Update Method
	public void updateUser(int id, String name, String email) throws SQLException {
		String sql = "UPDATE USER SET NAME=?, EMAIL=? WHERE ID=?";
		try (Connection conn = DataBase_Util.getConnection();
				PreparedStatement pStatement = conn.prepareStatement(sql)) {
			pStatement.setString(1, name);
			pStatement.setString(2, email);
			pStatement.setInt(3, id);
			int rows = pStatement.executeUpdate();
			System.out.println("No of rows updated: " + rows);

		}
	}

	// User Delete Method
	public void deleteUser(int id) throws SQLException {
		Connection conn = DataBase_Util.getConnection();
		String sql = "DELETE FROM USER WHERE ID=?";
		PreparedStatement pStatement = conn.prepareStatement(sql);
		pStatement.setInt(1, id);
		int rows = pStatement.executeUpdate();
		System.out.println("no of rows delete " + rows);

	}

	// User Fetch Method
	public void fetchUser() throws SQLException {
		Connection conn = DataBase_Util.getConnection();
		String sql = "SELECT * FROM USER";
		PreparedStatement pStatement = conn.prepareStatement(sql);
		ResultSet set = pStatement.executeQuery(sql);
		while (set.next()) {
			System.out.println("user id is: " + set.getInt(1));
			System.out.println("user name is: " + set.getString(2));
			System.out.println("user email is: " + set.getString(3));
			System.out.println("*************************************");
		}

	}
}
