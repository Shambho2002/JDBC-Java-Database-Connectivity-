package org.SpringJdbc.main;

import java.sql.PreparedStatement;
import java.util.Scanner;

import org.SpringJdbc.dbconfig.DBConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class ClientApplication {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(DBConfig.class);
		JdbcTemplate template = (JdbcTemplate) context.getBean("template");
		
		System.out.print("Enter Name : ");
		String name = input.nextLine();
		
		System.out.print("Enter Salary : ");
		double salary = input.nextDouble();
		
		int value = template.update("INSERT INTO employee VALUES('0',?,?)",(PreparedStatement ps) -> {
			ps.setString(1, name);
			ps.setDouble(2, salary);
		});
		
		String msg = value != 0?"Record Saved Successfully...":"Record not Saved!";
		System.out.println(msg);
	}

}
