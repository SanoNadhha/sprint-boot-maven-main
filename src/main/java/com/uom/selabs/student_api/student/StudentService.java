package com.uom.selabs.student_api.student;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

	private final Map<Long, Student> students = new LinkedHashMap<>();
	private long nextId = 1L;

	public StudentService() {
		create(new StudentRequest("Alice Johnson", "alice@example.com", 21));
		create(new StudentRequest("Bob Smith", "bob@example.com", 23));
	}

	public List<Student> findAll() {
		return new ArrayList<>(students.values());
	}

	public Student findById(Long id) {
		Student student = students.get(id);
		if (student == null) {
			throw new NoSuchElementException("Student not found: " + id);
		}
		return student;
	}

	public Student create(StudentRequest request) {
		Student student = new Student(nextId++, request.name(), request.email(), request.age());
		students.put(student.id(), student);
		return student;
	}

	public Student update(Long id, StudentRequest request) {
		if (!students.containsKey(id)) {
			throw new NoSuchElementException("Student not found: " + id);
		}

		Student student = new Student(id, request.name(), request.email(), request.age());
		students.put(id, student);
		return student;
	}

	public void delete(Long id) {
		if (students.remove(id) == null) {
			throw new NoSuchElementException("Student not found: " + id);
		}
	}
}