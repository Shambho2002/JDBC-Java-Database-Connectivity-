package org.springjdbc.repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springjdbc.model.Student;

@Repository("studentRepo")
public class StudentRepositoryImpl implements StudentRepository {

	@Autowired
	JdbcTemplate template; // JdbcTemplate template = new JdbcTemplate(); // Simple Object

	List<Student> studentList;

	@Override
	public boolean isAddStudent(Student model) {

		int value = template.update("INSERT INTO student VALUES('0',?,?)", (PreparedStatement ps) -> {
			// TODO Auto-generated method stub
			ps.setString(1, model.getName());
			ps.setDouble(2, model.getPer());
		});

		return value != 0 ? true : false;
	}

	@Override
	public Optional<List<Student>> getAllStudents() {
		// TODO Auto-generated method stub
		this.studentList = template.query("SELECT * FROM student", (ResultSet rs, int rowNum) -> {
			return new Student(rs.getInt(1), rs.getString(2), rs.getFloat(3));
		});
		return Optional.ofNullable(this.studentList);
	}

	@Override
	public boolean isDeleteStudent(int id) {
		// TODO Auto-generated method stub

		int value = template.update("DELETE FROM student WHERE id = ?", (PreparedStatement ps) -> {
			// TODO Auto-generated method stub
			ps.setInt(1, id);
		});
		return value != 0 ? true : false;
	}

	@Override
	public Student getUpdateStudent(Student model) {
		// TODO Auto-generated method stub

		int value = template.update("UPDATE student SET name = ?, percentage = ? where id = ?",
				(PreparedStatement ps) -> {
					// TODO Auto-generated method stub
					ps.setInt(3, model.getId());
					ps.setString(1, model.getName());
					ps.setFloat(2, model.getPer());
				});
		return value != 0 ? model : null;
	}

}
