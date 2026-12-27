package org.ProcedureOutCall;

import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.Types;
import java.sql.Connection;
import java.sql.CallableStatement;

import java.util.Scanner;

public class ProcedureCallOutParameter {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		// com.mysql.cj.jdbc.Driver driver = new com.mysql.cj.jdbc.Driver();
		// DriverManager.registerDriver(driver);
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connect = DriverManager.getConnection("jdbc:mysql://localhost:3306/firstjdbc", "Shambhu Sharma",
				"Sh@mbhu26");
		if (connect != null) {
			System.out.println("Database is Connected Successfully...");
			CallableStatement stmt = connect.prepareCall("{call getEmployeeSalaryById(?,?)}");
			stmt.registerOutParameter(1, Types.INTEGER);

			Scanner input = new Scanner(System.in);

			System.out.print("Enter Employee ID : ");
			int id = input.nextInt();

			stmt.setInt(2, id);

			boolean result = stmt.execute();
			if (!result) {
				int data = stmt.getInt(1);
				System.out.println("Employee salary is " + data);
			} else {
				System.out.println("Some problem is there!");
			}
		} else {
			System.out.println("Database is not connected!");
		}
	}

}
