package com.hoaiphong.validationdemo.repository;

import com.hoaiphong.validationdemo.entity.Student;
import com.hoaiphong.validationdemo.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {

    List<Subject> findByStudentIn(Set<Student> students);
}
