package com.example.student;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students") // Base path for all endpoints
@RequiredArgsConstructor        // Injects studentService automatically
public class StudentController {

    private final StudentService studentService;

    // POST http://localhost:8080/students/add
    @PostMapping("/add")
    public ResponseEntity<Student> post(@RequestBody Student student) {
        Student st = studentService.createStudent(student);
        return ResponseEntity.ok(st);
    }

    // GET http://localhost:8080/students/getall
    @GetMapping("/getall")
    public ResponseEntity<List<Student>> getAll() {
        List<Student> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }

    // GET http://localhost:8080/students/get/1
    @GetMapping("/get/{id}")
    public ResponseEntity<Student> get(@PathVariable long id) {
        Student st = studentService.getStudent(id);
        return st != null ? ResponseEntity.ok(st) : ResponseEntity.notFound().build();
    }

    // PUT http://localhost:8080/students/update/1
    @PutMapping("/update/{id}")
    public ResponseEntity<Student> put(@PathVariable long id, @RequestBody Student student) {
        Student st = studentService.updateStudent(id, student);
        return st != null ? ResponseEntity.ok(st) : ResponseEntity.notFound().build();
    }

    // DELETE http://localhost:8080/students/delete/1
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        boolean deleted = studentService.deleteStudent(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}