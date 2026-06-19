package com.abhi.LearningRestAPI.service.impl;

import com.abhi.LearningRestAPI.dto.AddStudentDto;
import com.abhi.LearningRestAPI.dto.StudentDto;
import com.abhi.LearningRestAPI.entity.Student;
import com.abhi.LearningRestAPI.repository.StudentRepository;
import com.abhi.LearningRestAPI.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentserviceImpl implements StudentService {
    @Override
    public StudentDto SearchbyEmail(String email) {
       Student student= sr.findByemail(email);
       StudentDto studentDto=mp.map(student, StudentDto.class);
        return studentDto;
    }

    @Override
    public Integer deleteByname(String name) {
        Integer n=sr.deletebyname(name);
        return n;
    }

    @Override
    public StudentDto partialUpdate(Long id, Map<String, Object> updates) {
        Student student=sr.findById(id).orElseThrow(()-> new RuntimeException("Student Data Not Found"));
        updates.forEach((field, value) -> {
            switch (field) {
                case "name":
                    student.setName((String) value);
                    break;
                case "email":
                    student.setEmail((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Field is not supported");
            }
        });
        Student savedStudent = sr.save(student);
        return mp.map(savedStudent, StudentDto.class);
    }

    @Override
    public StudentDto DeleteById(Long id) {
        Student student=sr.findById(id).orElseThrow(()->new RuntimeException("Not found the id"));
        StudentDto st=mp.map(student, StudentDto.class);
        sr.deleteById(id);
        return st;
    }

    @Override
    public void DeleteAllStudents() {
        sr.deleteAll();
    }

    @Override
    public StudentDto updateData(Long id, AddStudentDto addStudentDto) {
        Student student=sr.findById(id).orElseThrow(()-> new  RuntimeException("Not updated"));
      mp.map(addStudentDto,student);
      student=sr.save(student);
        return mp.map(student, StudentDto.class);
    }

    private final StudentRepository sr;
    private final ModelMapper mp;

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students=sr.findAll();

        return students.stream().map(student->mp.map(student, StudentDto.class)).toList();
    }

    @Override
    public StudentDto getStudentById(Long id) {
         Student student=sr.findById(id).orElseThrow(()->new IllegalArgumentException("not found by that Id"));
         return mp.map(student, StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentDto addStudentDto) {
        Student student=mp.map(addStudentDto,Student.class);
        Student student1=sr.save(student);
        return mp.map(student1, StudentDto.class);
    }


}
