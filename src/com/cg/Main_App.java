package com.cg;

import java.sql.SQLException;

public class Main_App {

	public static void main(String[] args) {

		UserDaos dao = new UserDaos();

		try {

			// INSERTING THE VALUES......

			System.out.println("--- 1. INSERT Initial User ---");
			dao.insertUser(5, "Navdeep", "nav@gmail.com");

			// UPDATING THE VALUES......

			System.out.println("\n--- 2. UPDATE User " + 5 + " ---");
			String newName = "Sandeep ";
			String newEmail = "san@gmail.com";

			dao.updateUser(5, newName, newEmail);

			// DELETING THE VALUES

			System.out.println("\n--- 4. DELETE User " + 5 + " ---");
			dao.deleteUser(5);

			// FETCHING THE VALUES

			System.out.println("\n--- 5. FETCH User ---");
			dao.fetchUser();

		} catch (SQLException e) {
			
			e.printStackTrace();
		}

	}
}
