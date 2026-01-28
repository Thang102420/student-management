package com.example.student.controller;

import com.example.student.entity.Student;
import com.example.student.repository.StudentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Yêu cầu 1: API thêm sinh viên
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        Student saved = studentRepository.save(student);
        return ResponseEntity.ok(saved);
    }

    // Yêu cầu 2: API xóa sinh viên
    @PostMapping("/delete/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (!studentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        studentRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

    // Yêu cầu 3: API tìm kiếm sinh viên theo tên
    @GetMapping("/search")
    public ResponseEntity<List<Student>> searchStudents(@RequestParam("name") String name) {
        List<Student> result = studentRepository.findByNameContainingIgnoreCase(name);
        return ResponseEntity.ok(result);
    }

    // Yêu cầu 4: API lấy sinh viên theo ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        Optional<Student> optionalStudent = studentRepository.findById(id);
        return optionalStudent.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Yêu cầu 5: API lấy danh sách sinh viên - Get All
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return ResponseEntity.ok(students);
    }

    // Yêu cầu 6: API cập nhật sinh viên
    @PostMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student updatedStudent) {
        Optional<Student> optionalStudent = studentRepository.findById(id);
        if (optionalStudent.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Student existing = optionalStudent.get();
        existing.setName(updatedStudent.getName());
        existing.setAge(updatedStudent.getAge());
        existing.setEmail(updatedStudent.getEmail());
        Student saved = studentRepository.save(existing);
        return ResponseEntity.ok(saved);
    }
}

