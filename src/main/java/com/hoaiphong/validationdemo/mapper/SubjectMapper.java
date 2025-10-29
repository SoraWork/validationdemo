package com.hoaiphong.validationdemo.mapper;

import com.hoaiphong.validationdemo.dto.request.SubjectRequest;
import com.hoaiphong.validationdemo.dto.response.SubjectResponse;
import com.hoaiphong.validationdemo.entity.Student;
import com.hoaiphong.validationdemo.entity.Subject;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.WARN)
public interface SubjectMapper {

    Subject toSubject(SubjectRequest subjectRequest);
    SubjectResponse toSubjectResponse(Subject subject);
    List<SubjectResponse> toResponses(List<Subject> subjects);
}
