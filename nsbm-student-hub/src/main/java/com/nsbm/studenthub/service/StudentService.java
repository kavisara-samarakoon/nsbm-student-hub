package com.nsbm.studenthub.service;

import com.nsbm.studenthub.dto.StudentRequest;
import com.nsbm.studenthub.dto.StudentResponse;
import org.springframework.data.domain.Page;

public interface StudentService {
    StudentResponse create(StudentRequest request);
    StudentResponse update(Long id, StudentRequest request);
    StudentResponse getById(Long id);
    void delete(Long id);
    Page<StudentResponse> list(int page, int size, String sortBy, String direction);
}
