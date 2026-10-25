package org.ResultSetMetaData;

import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

public class JDBCResultSetMetaData {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		// com.mysql.cj.jdbc.Driver driver = new com.mysql.cj.jdbc.Driver();
		// DriverManager.registerDriver(driver);
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connect = DriverManager.getConnection("jdbc:mysql://localhost:3306/firstjdbc", "Shambhu Sharma",
				"Sh@mbhu26");

		if (connect != null) {
			System.out.println("Database is Connected Successfully...");

			PreparedStatement stmt = connect.prepareStatement("SELECT * FROM employee");

			ResultSet rs = stmt.executeQuery();
			ResultSetMetaData rsmd = rs.getMetaData();

			int noColumn = rsmd.getColumnCount();
			System.out.println("Total number of Columns : " + noColumn);

			for (int i = 1; i <= noColumn; i++) {
				String colName = rsmd.getColumnName(i);
				String colType = rsmd.getColumnTypeName(i);
				int colSize = rsmd.getColumnDisplaySize(i);
				System.out.println(colName + "\t" + colType + "(" + colSize + ")");
			}

		} else {
			System.out.println("Database is Not Connected!");
		}
	}

}
