package org.SpringJDBC.dbConfig;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

public class DBClientApplication {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("dbconfig.xml");
		DriverManagerDataSource dataSource = (DriverManagerDataSource) context.getBean("dataSource");
		
		if(dataSource != null) {
			System.out.println("Database is Connected Successfully.");
		}
		else {
			System.out.println("Database is not Connected!");
		}
	}
}