package com.example.studentapi.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentapi.entity.Student;
import com.example.studentapi.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/students")
public class StudentController {
	private final StudentService service;

	public StudentController(StudentService service) {
		this.service = service;

	}

	@PostMapping
	public ResponseEntity<Student> create(@Valid @RequestBody Student s) {
		return ResponseEntity.ok(service.saveStudent(s));
	}

	@GetMapping
	public ResponseEntity<List<Student>> getAll() {
		return ResponseEntity.ok(service.getAllStudents());
	}

	@PutMapping("/{id}")
	public ResponseEntity<Student> update(@PathVariable Long id, @Valid @RequestBody Student s) {
		return ResponseEntity.ok(service.updateStudent(id, s));

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		service.deleteStudent(id);
		return ResponseEntity.noContent().build();
	}
}
