package org.ProcedureCall;

import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.CallableStatement;

import java.util.Scanner;

public class ProcedureCallJDBC {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		// com.mysql.cj.jdbc.Driver driver = new com.mysql.cj.jdbc.Driver();
		// DriverManager.registerDriver(driver);
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connect = DriverManager.getConnection("jdbc:mysql://localhost:3306/firstjdbc", "Shambhu Sharma",
				"Sh@mbhu26");
		if (connect != null) {
			System.out.println("Database is Connected Successfully...");
			CallableStatement stmt = connect.prepareCall("{call saveemp(?,?,?)}");

			Scanner input = new Scanner(System.in);

			System.out.print("Enter Employee ID : ");
			int id = input.nextInt();
			input.nextLine();

			System.out.print("Enter Employee Name : ");
			String name = input.nextLine();

			System.out.print("Enter Employee Salary : ");
			int salary = input.nextInt();

			stmt.setInt(1, id);
			stmt.setString(2, name);
			stmt.setInt(3, salary);

			boolean result = stmt.execute();
			if (!result) {
				System.out.println("Procedure executed Successfully...");
			} else {
				System.out.println("Procedure not executed!");
			}
		} else {
			System.out.println("Database is not Connected!");
		}
	}

}
