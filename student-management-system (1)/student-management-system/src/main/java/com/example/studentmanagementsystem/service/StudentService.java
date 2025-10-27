package com.example.studentmanagementsystem.service;

import com.example.studentmanagementsystem.model.Student;
import com.example.studentmanagementsystem.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // CREATE
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    // READ (All)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // READ (One by ID)
    public Optional<Student> getStudentById(int id) {
        return studentRepository.findById(id);
    }

    // UPDATE
    public Student updateStudent(int id, Student studentDetails) {
        // Find the existing student
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        // Update the fields
        existingStudent.setName(studentDetails.getName());
        existingStudent.setDepartment(studentDetails.getDepartment());
        existingStudent.setEmail(studentDetails.getEmail());

        // Save the updated student
        return studentRepository.save(existingStudent);
    }

    // DELETE
    public void deleteStudent(int id) {
        studentRepository.deleteById(id);
    }
}