package com.example.student;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor // Injects studentRepository automatically
public class StudentService {

    private final StudentRepository studentRepository;

    public Student createStudent(Student student) {
        student.setActive(true);
        return studentRepository.save(student);
    }

    public Student getStudent(long id) {

        return studentRepository.findById(id).orElse(null);
    }
    public List<Student> getAllStudents() {
        return studentRepository.findAllByActiveTrue();
    }

    public Student updateStudent(long id, Student student) {
        Optional<Student> exist = studentRepository.findById(id);
        if (exist.isEmpty()) {
            return null;
        }
        Student saved = exist.get();
        saved.setName(student.getName());
        saved.setAge(student.getAge());
        saved.setEmail(student.getEmail());
        saved.setActive(true);
        return studentRepository.save(saved);
    }

    public boolean deleteStudent(long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }
}