package com.abhi.LearningRestAPI.controller;

import com.abhi.LearningRestAPI.dto.AddStudentDto;
import com.abhi.LearningRestAPI.dto.StudentDto;
import com.abhi.LearningRestAPI.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class StudentController {
    private final StudentService ss;

@GetMapping("/student")
    public ResponseEntity<List<StudentDto>> getAllStudent(){
   return  ResponseEntity.ok(ss.getAllStudents());

}
@GetMapping("/student/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id){
    return ResponseEntity.ok(ss.getStudentById(id));
}
@PostMapping("/students")
    public ResponseEntity<StudentDto>  createNewStudent(@RequestBody AddStudentDto addStudentDto){
    System.out.println("data created");
    return ResponseEntity.status(HttpStatus.CREATED).body(ss.createNewStudent(addStudentDto));

    }
    @DeleteMapping("/student/{id}")
    public ResponseEntity<StudentDto> DeleteStudent(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.CREATED).body(ss.DeleteById(id));
    }
    @DeleteMapping("/students")
    public ResponseEntity<List<StudentDto>> DeleteAll(){
        ss.DeleteAllStudents();
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    @PutMapping("/students/{id}")
    public ResponseEntity<StudentDto> Update(@PathVariable Long id,@RequestBody AddStudentDto addStudentDto){
        return ResponseEntity.ok((ss.updateData(id, addStudentDto)));
    }
    @PatchMapping("/students/{id}")
    public ResponseEntity<StudentDto> patch(@PathVariable Long id, @RequestBody Map<String ,Object> updates){
        return ResponseEntity.ok(ss.partialUpdate(id,updates));
    }
    @GetMapping("/students/{email}")
    public ResponseEntity<StudentDto> searchByName(@PathVariable String email){
    return ResponseEntity.ok(ss.SearchbyEmail(email));


    }
    @DeleteMapping("/studento/{name}")
    public ResponseEntity<Integer> deleteName(@PathVariable String name){
        return ResponseEntity.status(HttpStatus.CREATED).body(ss.deleteByname(name));
    }
}
