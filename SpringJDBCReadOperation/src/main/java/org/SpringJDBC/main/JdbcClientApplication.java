package org.SpringJDBC.main;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.SpringJDBC.dbconfig.DBConfig;
import org.SpringJDBC.model.EmpParam;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

public class JdbcClientApplication {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(DBConfig.class);
		JdbcTemplate template = (JdbcTemplate) context.getBean("template");
		
		RowMapper<EmpParam> mapper = new RowMapper<EmpParam>() {

			@Override
			public EmpParam mapRow(ResultSet rs, int rowNum) throws SQLException {
				// TODO Auto-generated method stub
				EmpParam emp = new EmpParam();
				emp.setId(rs.getInt(1));
				emp.setName(rs.getString(2));
				emp.setSalary(rs.getDouble(3));
				return emp;
			}
			
		};
		
		List<EmpParam> list = template.query("SELECT * FROM employee", mapper);
		list.forEach((emp)->System.out.println(emp.getId()+"\t"+emp.getName()+"\t"+emp.getSalary()));
	}

}
