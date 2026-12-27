package org.SpringJDBC.main;

import java.util.Scanner;

import org.SpringJDBC.dbconfig.DBConfig;
import org.SpringJDBC.model.EmpParam;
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
		
		EmpParam stmt = new EmpParam();
		stmt.setName(name);
		stmt.setSalary(salary);
		
		int value = template.update("INSERT INTO employee VALUES('0',?,?)", stmt);
		if(value != 0){
			System.out.println("Record Saved Successfully...");
		}
		else {
			System.out.println("Record not Saved!");
		}
	}

}
