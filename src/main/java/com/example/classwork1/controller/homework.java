package com.example.classwork1.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.*;

import com.example.classwork1.controller.Models.Student;

@Controller
public class homework {
	@GetMapping("/student-info")
	public String student(Model model) {
		Student student = new Student(101,"Anjali Sharma",(float)92.5);
		model.addAttribute("student", student);
		return "student-info";
	}
	@GetMapping("/student-list")
	public String students(Model model) {
		List<Student> students = new ArrayList<>();
		students.add(new Student(101,"Anjali Sharma",(float)92.5));
		students.add(new Student(102,"Rohit Mehta",(float)86.));
		students.add(new Student(103,"Sneha Iyer",(float)75.6));
		model.addAttribute("students", students);
		return "students-list";
	}

}
