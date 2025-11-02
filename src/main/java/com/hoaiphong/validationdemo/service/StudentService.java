package com.hoaiphong.validationdemo.service;

import com.hoaiphong.validationdemo.dto.request.StudentRequest;
import com.hoaiphong.validationdemo.dto.response.StudentResponse;
import com.hoaiphong.validationdemo.entity.Student;
import com.hoaiphong.validationdemo.entity.Subject;
import com.hoaiphong.validationdemo.exception.ResourceNotFoundException;
import com.hoaiphong.validationdemo.mapper.StudentMapper;
import com.hoaiphong.validationdemo.repository.StudentRepository;
import com.hoaiphong.validationdemo.repository.SubjectRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Table;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.time.LocalDate;
import java.time.Period;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final SubjectService subjectService;
    private final SubjectRepository subjectRepository;
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    @PersistenceContext
    private final EntityManager em;


   @Transactional(noRollbackFor = Throwable.class)
    public StudentResponse createStudent(StudentRequest request) {
        Student student = new Student();
        student.setName("Doan Doan");
        studentRepository.save(student);
        try {
            subjectService.saveSubject(student);
        }catch (Exception e){

        }
        return studentMapper.toResponse(student);
    }





//    public List<StudentResponse> getAllStudents() {
//        return studentMapper.toResponses(studentRepository.findAll());
//    }
public Page<StudentResponse> getAllStudents(int page, int size) {
    //  Pagination (ví dụ page 0, size 2)
    Pageable pageable = PageRequest.of(page, size);

    //  Lấy page Student
    Page<Student> studentsPage = studentRepository.findAll(pageable);
    List<Student> students = studentsPage.getContent();

    //  Lấy tất cả Subject của các student trong page
    Set<Student> studentSet = new HashSet<>(students);
    List<Subject> subjects = subjectRepository.findByStudentIn(studentSet);

    //  Map Subject vào Student
    Map<Long, Set<Subject>> subjectsMap = subjects.stream()
            .collect(Collectors.groupingBy(
                    s -> s.getStudent().getId(),
                    Collectors.toSet()
            ));

    students.forEach(student -> student.setSubjects(
            subjectsMap.getOrDefault(student.getId(), Set.of())
    ));

    //  Map sang DTO bằng MapStruct
    List<StudentResponse> content = students.stream()
            .map(studentMapper::toResponse)
            .toList();

    //  Trả Page<StudentResponse>
    return new PageImpl<>(content, pageable, studentsPage.getTotalElements());
}

    public StudentResponse updateStudent(Long id, StudentRequest request) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Không tìm thấy sinh viên với ID: " + id));

        existing.setName(request.getName());
        existing.setEmail(request.getEmail());
        existing.setGender(request.getGender());
        existing.setPassword(request.getPassword());

        if (request.getDateOfBirth() != null) {
            int age = Period.between(request.getDateOfBirth(), LocalDate.now()).getYears();
            existing.setAge(age);
        }

        // cập nhật danh sách subject
        if (request.getSubjects() != null) {
            existing.getSubjects().clear();
            List<Subject> updatedSubjects = studentMapper.toSubjectEntities(request.getSubjects());
            updatedSubjects.forEach(s -> s.setStudent(existing));
            existing.getSubjects().addAll(updatedSubjects);
        }

        Student updated = studentRepository.save(existing);
        return studentMapper.toResponse(updated);
    }

    public List<StudentResponse> findStudents(String name) {
        List<Student> students;

        if (name == null || name.isBlank()) {
            // Nếu không truyền name → lấy tất cả
            students = studentRepository.findAll();
        } else {
            // Nếu có name → tìm theo name (Optional)
            Student student = studentRepository.findByName(name)
                    .orElseThrow(() -> new EntityNotFoundException("Không tìm thấy học sinh với tên: " + name));
            students = List.of(student);
        }

        return students.stream()
                .map(studentMapper::toResponse)
                .toList();
    }

    public StudentResponse getStudentById(Long id) {
        // Gọi method với JOIN FETCH
        Student student = studentRepository.findByIdWithSubjects(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sinh viên với ID: " + id));
        return studentMapper.toResponse(student);
    }

    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sinh viên với ID: " + id));
        studentRepository.delete(student); // cascade remove: xóa luôn Subject
    }
}
