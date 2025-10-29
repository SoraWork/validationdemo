package com.hoaiphong.validationdemo.controller;

import com.hoaiphong.validationdemo.dto.request.StudentRequest;
import com.hoaiphong.validationdemo.dto.response.StudentResponse;
import com.hoaiphong.validationdemo.groups.OnCreate;
import com.hoaiphong.validationdemo.groups.OnUpdate;
import com.hoaiphong.validationdemo.service.StudentService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.groups.Default;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/students")
@Validated
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<StudentResponse> createStudent(@Validated({OnCreate.class,Default.class}) @RequestBody StudentRequest request) {
        return ResponseEntity.ok(studentService.createStudent(request));
    }

    @GetMapping
    public ResponseEntity<Page<StudentResponse>> getAllStudents(
            @RequestParam(defaultValue = "0")
            @Min(value = 0, message = "Page không được âm (phải >= 0)") int page,
            @RequestParam(defaultValue = "5")
            @Max(value = 50, message = "Size phải >= 50") int size
    ) {
        return ResponseEntity.ok(studentService.getAllStudents(page, size));
    }


    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudent(
            @PathVariable Long id,
            @Validated({OnUpdate.class, Default.class}) @RequestBody StudentRequest request) {
        return ResponseEntity.ok(studentService.updateStudent(id, request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getStudentById(@PathVariable Long id) {
        StudentResponse response = studentService.getStudentById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<List<StudentResponse>> findStudents(
            @RequestParam(defaultValue = "") String name
    ) {
        List<StudentResponse> students = studentService.findStudents(name);
        return ResponseEntity.ok(students);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

}
