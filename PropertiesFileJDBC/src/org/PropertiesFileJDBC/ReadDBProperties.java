package org.PropertiesFileJDBC;

import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.Connection;

import java.util.Properties;

import java.io.File;
import java.io.FileInputStream;

public class ReadDBProperties {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		File file = new File("");
		String path = file.getAbsoluteFile() + "\\src\\resources\\application.properties";
		
		FileInputStream fileInputStream = new FileInputStream(path);
		
		Properties properties = new Properties();
		properties.load(fileInputStream);
		
		String driverName = properties.getProperty("driver");
		String url = properties.getProperty("url");
		String username = properties.getProperty("username");
		String password = properties.getProperty("password");
		
		Class.forName(driverName);
		
		Connection connect = DriverManager.getConnection(url, username, password);
		if (connect != null) {
			System.out.println("Database is Connected Successfully...");
		} else {
			System.out.println("Database is not connected!");
		}
	}

}
