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
		
		System.out.print("Enter ID : ");
		int id = input.nextInt();
		
		int value = template.update("DELETE FROM employee WHERE id = ?", (PreparedStatement ps) -> {
			ps.setInt(1, id);
		});
		
		String msg = value != 0?"Record deleted Successfully...":"Record not deleted!";
		System.out.println(msg);
	}

}
