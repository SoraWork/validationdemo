package com.hoaiphong.validationdemo.service;

import com.hoaiphong.validationdemo.entity.Student;
import com.hoaiphong.validationdemo.entity.Subject;
import com.hoaiphong.validationdemo.repository.SubjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service

public class SubjectService {

    private final SubjectRepository subjectRepository;

    public SubjectService(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }


    public void saveSubject(Student student) {
//        Subject subject = new Subject();
//        subject.setStudent(student);
//        subject.setSubjectName("11");
//        subject.setScore(5d);
//        Subject subject2 = new Subject();
//        subject2.setStudent(student);
//        subject2.setSubjectName("22");
//        subject2.setScore(100d);
//
//        List<Subject> subjects = new ArrayList<>();
//        subjects.add(subject);
//        subjects.add(subject2);
//
//        subjectRepository.saveAll(subjects);
        throw new RuntimeException("2222");
    }
}
