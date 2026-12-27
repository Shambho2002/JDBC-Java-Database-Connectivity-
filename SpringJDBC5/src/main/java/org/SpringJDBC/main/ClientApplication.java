package org.SpringJDBC.main;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import org.SpringJDBC.dbconfig.DBConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;

public class ClientApplication {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(DBConfig.class);
		JdbcTemplate template = (JdbcTemplate) context.getBean("template");
		
		System.out.print("Enter Name : ");
		String name = input.nextLine();
		
		System.out.print("Enter Salary : ");
		double salary = input.nextDouble();
		
		PreparedStatementSetter stmt = new PreparedStatementSetter() {
			public void setValues(PreparedStatement ps) throws SQLException{
				ps.setString(1, name);
				ps.setDouble(2, salary);
			}
		};
		
		int value = template.update("INSERT INTO employee VALUES('0',?,?)", stmt);
		
		if(value != 0) {
			System.out.println("Record saved Successfully...");
		}
		else {
			System.out.println("Record not saved!");
		}
	}

}
