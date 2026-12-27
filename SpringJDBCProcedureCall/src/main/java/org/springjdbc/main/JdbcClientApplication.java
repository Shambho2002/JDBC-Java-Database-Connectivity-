package org.springjdbc.main;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springjdbc.dbconfig.DBConfig;

public class JdbcClientApplication {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(DBConfig.class);
		SimpleJdbcCall jdbccall = (SimpleJdbcCall) context.getBean("simplecall");
		jdbccall.withProcedureName("saveemp");
		
		System.out.print("Enter Name : ");
		String name = input.nextLine();
		
		System.out.print("Enter Salary : ");
		double salary = input.nextDouble();
		
		Map<String, Object> map = new LinkedHashMap<String, Object>();
		map.put("name", name);
		map.put("salary", salary);
		
		Map<String, Object> result = jdbccall.execute(map);
		System.out.println("Data Saved : "+result);
	}
}
