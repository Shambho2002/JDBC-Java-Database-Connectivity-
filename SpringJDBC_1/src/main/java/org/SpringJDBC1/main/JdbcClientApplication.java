package org.SpringJDBC1.main;

import java.util.Scanner;

import org.SpringJDBC1.dbconfig.DBConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class JdbcClientApplication {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		// ClassPathXmlApplicationContext context = new
		// ClassPathXmlApplicationContext("test.xml");

		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(DBConfig.class);
		JdbcTemplate template = (JdbcTemplate) context.getBean("template");
//		template.execute("INSERT INTO employee VALUES('0', 'xyz', '10000')");
		
		System.out.print("Enter Name : ");
		String name = input.nextLine();
		
		System.out.print("Enter Salary : ");
		double salary = input.nextDouble();
		
		template.execute("INSERT INTO employee VALUES('0', '"+name+"', "+salary+")");

		System.out.println("Record Saved Successfully...");
	}

}
