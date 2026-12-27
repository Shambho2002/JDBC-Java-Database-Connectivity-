package org.SpringJDBC.main;

import java.sql.PreparedStatement;
import java.util.Scanner;

import org.SpringJDBC.dbconfig.DBConfig;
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
		
		System.out.print("Enter ID : ");
		int id = input.nextInt();
		
		int value = template.update("UPDATE employee SET name = ?, salary = ? WHERE id = ?", (PreparedStatement ps) -> {
			ps.setString(1, name);
			ps.setDouble(2, salary);
			ps.setInt(3, id);
		});
		
		String msg = value != 0?"Record updated Successfully...":"Record not updated!";
		System.out.println(msg);
	}

}
