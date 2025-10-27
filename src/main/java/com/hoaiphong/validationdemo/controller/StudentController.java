package com.hoaiphong.validationdemo.controller;

import com.hoaiphong.validationdemo.dto.StudentRequest;
import com.hoaiphong.validationdemo.entity.Student;
import com.hoaiphong.validationdemo.repository.StudentRepository;
import com.hoaiphong.validationdemo.groups.*;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @PostMapping
    public ResponseEntity<?> create(@Validated(OnCreate.class) @RequestBody StudentRequest req) {
        Student student = new Student();
        student.setName(req.getName());
        student.setAge(req.getAge());
        student.setEmail(req.getEmail());
        student.setGender(req.getGender());
        student.setPassword(req.getPassword());
        studentRepository.save(student);
        return ResponseEntity.ok("Tạo sinh viên thành công!");
    }

    @PutMapping
    public ResponseEntity<?> update(@Validated(OnUpdate.class) @RequestBody StudentRequest req) {
        Student student = studentRepository.findById(req.getId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sinh viên"));
        student.setName(req.getName());
        student.setAge(req.getAge());
        studentRepository.save(student);
        return ResponseEntity.ok("Cập nhật thành công!");
    }
}
