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
		
		List<Employee> list = template.query("SELECT * FROM employee", (ResultSet rs, int rowNum) -> {
			// TODO Auto-generated method stub
			Employee emp = new Employee();
			emp.setId(rs.getInt(1));
			emp.setName(rs.getString(2));
			emp.setSalary(rs.getDouble(3));
			return emp;
			});
		
		list.forEach((emp) -> System.out.println(emp.getId()+"\t"+emp.getName()+"\t"+emp.getSalary()));
	}

}
