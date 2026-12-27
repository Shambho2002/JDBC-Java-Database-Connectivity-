package org.SpringJDBC.model;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.springframework.jdbc.core.PreparedStatementSetter;

public class EmpParam implements PreparedStatementSetter {
	private String name;
	private double salary;

	public EmpParam() {} // default constructor
	public EmpParam(String name, double salary) {
		this.name = name;
		this.salary = salary;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public void setValues(PreparedStatement ps) throws SQLException {
		ps.setString(1, name);
		ps.setDouble(2, salary);
	}
}
