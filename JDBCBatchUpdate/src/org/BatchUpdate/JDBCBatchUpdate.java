package org.BatchUpdate;

import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;

import java.io.FileReader;
import java.io.BufferedReader;

public class JDBCBatchUpdate {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		FileReader fileReader = new FileReader(
				"E:\\GIRI'S TECH HUB\\Java Full Stack Course\\JavaPrograms\\DSA_Series\\FileHandling\\Programs\\Practice\\Shambhu\\data.CSV");
		BufferedReader bufferedReader = new BufferedReader(fileReader);
		String data;
		int[] value;
		
		Connection connect = DriverManager.getConnection("jdbc:mysql://localhost:3306/firstjdbc", "Shambhu Sharma", "Sh@mbhu26");
		if(connect != null) {
			System.out.println("Database is Connected Successfully...");
			
			PreparedStatement stmt = connect.prepareStatement("INSERT INTO employee VALUES(?,?,?)");
			
			while((data = bufferedReader.readLine()) != null) {
				String cols[] = data.split(",");
				stmt.setInt(1, Integer.parseInt(cols[0]));
				stmt.setString(2, cols[1]);
				stmt.setInt(3, Integer.parseInt(cols[2]));
				stmt.addBatch();
			}
			
			value = stmt.executeBatch();
			
			if(value.length > 0) {
				System.out.println("Number of record saved in database "+value.length);
			}
			else {
				System.out.println("Data not save");
			}
			
		}
		else {
			System.out.println("Database is not connected!");
		}
		
	}

}
