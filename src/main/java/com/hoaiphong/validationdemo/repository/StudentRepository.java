package com.hoaiphong.validationdemo.repository;


import com.hoaiphong.validationdemo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    boolean existsByEmail(String email);
    Optional<Student> findByEmail(String email);


    List<Student> findAll();
    @Query()
    Optional<Student> findByName(String name);

    @Query("SELECT s FROM Student s LEFT JOIN FETCH s.subjects WHERE s.id = :id")
    Optional<Student> findByIdWithSubjects(Long id);
}