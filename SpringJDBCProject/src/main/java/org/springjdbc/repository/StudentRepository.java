package org.springjdbc.repository;

import java.util.List;
import java.util.Optional;

import org.springjdbc.model.Student;

public interface StudentRepository {
	public abstract boolean isAddStudent(Student model);
	public abstract Optional<List<Student>> getAllStudents();
	public abstract boolean isDeleteStudent(int id);
	public abstract Student getUpdateStudent(Student model);
}
