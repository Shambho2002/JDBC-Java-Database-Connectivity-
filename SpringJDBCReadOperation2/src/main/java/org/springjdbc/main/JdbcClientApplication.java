package org.springjdbc.main;

import java.sql.ResultSet;
import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springjdbc.dbconfig.DBConfig;
import org.springjdbc.model.Employee;

public class JdbcClientApplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(DBConfig.class);
		JdbcTemplate template = (JdbcTemplate) context.getBean("template");
		
		List<Employee> list = template.query("SELECT * FROM employee", (ResultSet rs, int rowNum) -> new Employee(rs.getInt(1),rs.getString(2),rs.getDouble(3)));
		list.forEach((emp) -> System.out.println(emp.getId()+"\t"+emp.getName()+"\t"+emp.getSalary()));
	}

}
