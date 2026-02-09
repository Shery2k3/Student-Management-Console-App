package com.example.month1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class StudentManagementApp {

	public static void main(String[] args) {
		ApplicationContext context;
		context = SpringApplication.run(StudentManagementApp.class, args);
//
//		Student student = context.getBean("student", Student.class);
//		student.test();

	}
}

