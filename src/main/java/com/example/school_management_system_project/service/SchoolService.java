package com.example.school_management_system_project.service;

import com.example.school_management_system_project.entity.School;
import com.example.school_management_system_project.repository.SchoolRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SchoolService {

    private final SchoolRepository schoolRepository;

    public List<School> getAllSchools() {
        return schoolRepository.findAll();
    }

    public Optional<School> getSchoolById(Long id) {
        return schoolRepository.findById(id);
    }

    public School createSchool(School school) {
        if (schoolRepository.existsByName(school.getName())) {
            throw new IllegalArgumentException("School with this name already exists");
        }
        return schoolRepository.save(school);
    }

    public School updateSchool(Long id, School schoolDetails) {
        School school = schoolRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("School not found with id: " + id));

        school.setName(schoolDetails.getName());
        school.setAddress(schoolDetails.getAddress());

        return schoolRepository.save(school);
    }

    public void deleteSchool(Long id) {
        if (!schoolRepository.existsById(id)) {
            throw new IllegalArgumentException("School not found with id: " + id);
        }
        schoolRepository.deleteById(id);
    }

    public Optional<School> findByName(String name) {
        return schoolRepository.findByName(name);
    }
}