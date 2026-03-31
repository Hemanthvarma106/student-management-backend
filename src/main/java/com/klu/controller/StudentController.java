package com.klu.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.klu.model.Student;
import com.klu.service.StudentService;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins="http://localhost:5173")
public class StudentController {

 @Autowired
 private StudentService service;

 @PostMapping
 public Student add(@RequestBody Student s){
   return service.saveStudent(s);
 }

 @GetMapping
 public List<Student> getAll(){
   return service.getAllStudents();
 }

 @DeleteMapping("/{id}")
 public void delete(@PathVariable Long id){
   service.deleteStudent(id);
 }
}