package org.springjdbc.main;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.RowMapper;
import org.springjdbc.dbconfig.DBConfig;
import org.springjdbc.model.Employee;

public class JdbcClientApplication {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(DBConfig.class);
		JdbcTemplate template = (JdbcTemplate) context.getBean("template");

		System.out.print("Enter name : ");
		String name = input.nextLine();
		
		
		PreparedStatementSetter ps = new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				// TODO Auto-generated method stub
				ps.setString(1, name);
			}
			
		};

		RowMapper<Employee> mapper = new RowMapper<Employee>() {

			@Override
			public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
				// TODO Auto-generated method stub
				Employee emp = new Employee(rs.getInt(1), rs.getString(2), rs.getDouble(3));
				return emp;
			}
			
		};
		
		List<Employee> list = template.query("SELECT * FROM employee WHERE name = ?", ps, mapper);
		System.out.println("list:::"+list);
		list.forEach((emp) -> System.out.println(emp.getId()+"\t"+emp.getName()+"\t"+emp.getSalary()));
	}
}
