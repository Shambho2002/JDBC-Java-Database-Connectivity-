package org.ReadCSVFile;

import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;

import java.io.BufferedReader;
import java.io.FileReader;

public class ReadCSVJDBC {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		FileReader fileReader = new FileReader(
				"E:\\GIRI'S TECH HUB\\Java Full Stack Course\\JavaPrograms\\DSA_Series\\FileHandling\\Programs\\Practice\\Shambhu\\data.CSV");
		BufferedReader br = new BufferedReader(fileReader);
		String data;
		int value = 0;
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connect = DriverManager.getConnection("jdbc:mysql://localhost:3306/firstjdbc", "Shambhu Sharma",
				"Sh@mbhu26");
		if (connect != null) {
			System.out.println("Database is Connected Successfully...");
			while ((data = br.readLine()) != null) {
				String cols[] = data.split(",");
				PreparedStatement stmt = connect.prepareStatement("INSERT INTO employee VALUES(?,?,?)");
				stmt.setInt(1, Integer.parseInt(cols[0]));
				stmt.setString(2, cols[1]);
				stmt.setInt(3, Integer.parseInt(cols[2]));
				value = stmt.executeUpdate();
			}

			if (value != 0) {
				System.out.println("Data is Saved Successfully...");
			} else {
				System.out.println("Data is not saved!");
			}
		} else {
			System.out.println("Database is not connected!");
		}
	}

}
