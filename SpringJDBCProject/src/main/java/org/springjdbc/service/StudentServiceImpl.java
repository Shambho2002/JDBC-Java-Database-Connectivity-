package org.springjdbc.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springjdbc.model.Student;
import org.springjdbc.repository.StudentRepository;

@Service("studentService")
public class StudentServiceImpl implements StudentService{

	@Autowired
	StudentRepository studentRepo; // StudentRepository studentRepo = new StudentRepositoryImpl(); // Upcasting Technique
	
	@Override
	public boolean isAddStudent(Student model) {
		// TODO Auto-generated method stub
		return studentRepo.isAddStudent(model);
	}

	@Override
	public Optional<List<Student>> getAllStudents() {
		// TODO Auto-generated method stub
		return studentRepo.getAllStudents();
	}

	@Override
	public boolean isDeleteStudent(int id) {
		// TODO Auto-generated method stub
		return studentRepo.isDeleteStudent(id);
	}

	@Override
	public Student getUpdateStudent(Student model) {
		// TODO Auto-generated method stub
		return studentRepo.getUpdateStudent(model);
	}

}
