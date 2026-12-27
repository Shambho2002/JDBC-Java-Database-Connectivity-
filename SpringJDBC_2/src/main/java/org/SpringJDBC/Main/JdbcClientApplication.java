package org.SpringJDBC.Main;

import java.util.Scanner;

import org.SpringJDBC2.dbconfig.DBConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class JdbcClientApplication {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(DBConfig.class);
		JdbcTemplate template = (JdbcTemplate) context.getBean("template");
		
		System.out.print("Enter Name : ");
		String name = input.nextLine();
		
		System.out.print("Enter Salary : ");
		double salary = input.nextDouble();
		
		int value = template.update("INSERT INTO employee VALUES('0',?,?)", new Object[] {name, salary});
		
		if(value != 0) {
			System.out.println("Record Saved Successfully...");
		}
		else {
			System.out.println("Record not Saved!");
		}
	}

}
