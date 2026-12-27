package org.springjdbc.clientapp;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springjdbc.dbconfig.DBConfig;
import org.springjdbc.model.Student;
import org.springjdbc.service.StudentService;

public class JdbcClientApplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);

		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(DBConfig.class);
		StudentService studentService = (StudentService) context.getBean("studentService");

		do {
			System.out.println("\n");
			System.out.println("[0] : EXIT");
			System.out.println("[1] : INSERT");
			System.out.println("[2] : DELETE");
			System.out.println("[3] : UPDATE");
			System.out.println("[4] : SELECT");

			System.out.print("Enter Choice : ");
			int choice = input.nextInt();

			switch (choice) {

			case 0:
				System.out.println("Exiting...");
				System.exit(0);
				break;

			case 1:
				input.nextLine();
				System.out.print("Enter Student Name : ");
				String name = input.nextLine();

				System.out.print("Enter Student Percentage : ");
				float per = input.nextFloat();

				Student student = new Student();
				student.setName(name);
				student.setPer(per);

				boolean result = studentService.isAddStudent(student);
				String msg = result ? "\nStudent Saved Successfully..." : "\nStudent Not Saved!";
				System.out.println(msg);
				break;

			case 2:
				System.out.print("Enter Student ID : ");
				int id = input.nextInt();

				result = studentService.isDeleteStudent(id);
				msg = result ? "\nStudent Deleted Successfully..." : "\nStudent ID Not Found for Delete!";
				System.out.println(msg);
				break;

			case 3:
				System.out.println("Enter Student ID : ");
				id = input.nextInt();
				input.nextLine();

				System.out.println("Enter Student Name : ");
				name = input.nextLine();

				System.out.println("Enter Student Percentage : ");
				per = input.nextFloat();

				student = new Student();
				student.setId(id);
				student.setName(name);
				student.setPer(per);

				Student model = studentService.getUpdateStudent(student);
				if (model != null) {
					System.out.println("Updated Information of Student");
					System.out.println(model.getId() + "\t" + model.getName() + "\t" + model.getPer());
				} else {
					System.out.println("Student Data Not Found for Update.");
				}
				break;

			case 4:
				Optional<List<Student>> object = studentService.getAllStudents();
				if (object.isPresent()) {
					List<Student> list = object.get();
					list.forEach((students) -> System.out
							.println(students.getId() + "\t" + students.getName() + "\t" + students.getPer()));
				} else {
					System.out.println("Students Not Added Yet!");
				}
				break;

			default:
				System.out.println("INVALID CHOICE !!!");
			}
		} while (true);
	}

}
