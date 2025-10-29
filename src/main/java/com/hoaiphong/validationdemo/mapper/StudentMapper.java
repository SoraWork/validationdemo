package com.hoaiphong.validationdemo.mapper;

import com.hoaiphong.validationdemo.dto.request.StudentRequest;
import com.hoaiphong.validationdemo.dto.request.SubjectRequest;
import com.hoaiphong.validationdemo.dto.response.StudentResponse;
import com.hoaiphong.validationdemo.entity.*;
import org.mapstruct.*;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.WARN, uses = {SubjectMapper.class})
public interface StudentMapper {
    @Mapping(source = "subjects", target = "subjects")
    Student toEntity(StudentRequest request);
    @AfterMapping
    default void linkSubjects(StudentRequest request, @MappingTarget Student student) {
        if (student.getSubjects() != null) {
            student.getSubjects().forEach(subject -> subject.setStudent(student));
        }
        if (request.getDateOfBirth() != null) {
            int age = Period.between(request.getDateOfBirth(), LocalDate.now()).getYears();
            student.setAge(age);
        }
    }
    List<Subject> toSubjectEntities(List<SubjectRequest> requests);

    @Mapping(source = "subjects",target = "subjects")
    StudentResponse toResponse(Student student);
    List<StudentResponse> toResponses(List<Student> students);


}
