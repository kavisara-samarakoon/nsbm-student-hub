package com.nsbm.studenthub.service.impl;

import com.nsbm.studenthub.dto.StudentRequest;
import com.nsbm.studenthub.dto.StudentResponse;
import com.nsbm.studenthub.entity.Student;
import com.nsbm.studenthub.exception.NotFoundException;
import com.nsbm.studenthub.exception.ValidationException;
import com.nsbm.studenthub.repository.StudentRepository;
import com.nsbm.studenthub.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repo;

    @Override
    public StudentResponse create(StudentRequest request) {
        if (repo.existsByEmail(request.getEmail())) {
            throw new ValidationException("Email already exists");
        }

        Student saved = repo.save(Student.builder()
                .name(request.getName())
                .email(request.getEmail())
                .batch(request.getBatch())
                .gpa(request.getGpa())
                .build());

        return toResponse(saved);
    }

    @Override
    public StudentResponse update(Long id, StudentRequest request) {
        Student s = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found"));

        if (!s.getEmail().equals(request.getEmail()) && repo.existsByEmail(request.getEmail())) {
            throw new ValidationException("Email already exists");
        }

        s.setName(request.getName());
        s.setEmail(request.getEmail());
        s.setBatch(request.getBatch());
        s.setGpa(request.getGpa());

        return toResponse(repo.save(s));
    }

    @Override
    public StudentResponse getById(Long id) {
        return repo.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NotFoundException("Student not found"));
    }

    @Override
    public void delete(Long id) {
        Student s = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found"));
        repo.delete(s);
    }

    @Override
    public Page<StudentResponse> list(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return repo.findAll(pageable).map(this::toResponse);
    }

    private StudentResponse toResponse(Student s) {
        return StudentResponse.builder()
                .id(s.getId())
                .name(s.getName())
                .email(s.getEmail())
                .batch(s.getBatch())
                .gpa(s.getGpa())
                .build();
    }
}
