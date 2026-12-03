package com.example.StudentRegManagement.Services;

import com.example.StudentRegManagement.Repository.StudentRepository;
import com.example.StudentRegManagement.models.Student;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void registerStudent(Student student) {
        studentRepository.saveStudent(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAllStudents();
    }

}