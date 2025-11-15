package com.example.studentapi.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.example.studentapi.entity.Student;
import com.example.studentapi.repository.StudentRepository;

@Service
public class StudentService {
	private final StudentRepository repo;

	public StudentService(StudentRepository repo) {
		this.repo = repo;

	}

	public Student saveStudent(Student s) {
		s.calculateResults();
		return repo.save(s);
	}

	public List<Student> getAllStudents() {
		return repo.findAll();
	}

	public Student updateStudent(Long id, Student updated) {
		return repo.findById(id).map(student -> {
			student.setName(updated.getName());
			student.setAge(updated.getAge());
			student.setMark1(updated.getMark1());
			student.setMark2(updated.getMark2());
			student.setMark3(updated.getMark3());
			student.setMark4(updated.getMark4());
			student.setMark5(updated.getMark5());
			student.calculateResults();
			return repo.save(student);
		}).orElseThrow(() -> new RuntimeException("Student not found"));

	}

	public void deleteStudent(Long id) {
		repo.deleteById(id);
	}

}
