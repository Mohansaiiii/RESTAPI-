package com.abhi.LearningRestAPI.service;

import com.abhi.LearningRestAPI.dto.AddStudentDto;
import com.abhi.LearningRestAPI.dto.StudentDto;

import java.util.List;
import java.util.Map;

public interface StudentService {
    List<StudentDto> getAllStudents();
    StudentDto getStudentById(Long id);

    StudentDto createNewStudent(AddStudentDto addStudentDto);
    StudentDto DeleteById(Long id);
    void DeleteAllStudents();
    StudentDto updateData(Long id, AddStudentDto addStudentDto);

    StudentDto partialUpdate(Long id, Map<String, Object> updates);
    StudentDto SearchbyEmail(String email);
    Integer deleteByname(String name);
}
