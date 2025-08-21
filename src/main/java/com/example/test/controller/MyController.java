package com.example.test.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.test.dto.StudentDto;
import com.example.test.entity.StudentEntity;
import com.example.test.service.StudentService;

@RestController
public class MyController {

    
	
	
	@Autowired
	private StudentService studentService;

	
	
	@GetMapping("/api/test")
	public String test() {
		return "Prince";
	}
	
	
	@PostMapping("/api/insertStudent")
	public ResponseEntity<StudentEntity> insertStudent(@RequestBody StudentDto studentDto) {
		
		
		StudentEntity s=studentService.insertService(studentDto);
		
		return ResponseEntity.status(HttpStatusCode.valueOf(201)).body(s);
		
	}
	
	
	@GetMapping("/api/getAllStudents")
	public ResponseEntity<List<StudentEntity>> getAllStudents() {
		
		 List<StudentEntity>allStudent=studentService.getAllStudentService();
		 
		 return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(allStudent);
		
	}
	
	
	@DeleteMapping("/api/deleteStudent/{id}")
	public ResponseEntity<String> deleteStudentById(@PathVariable int id) {
		
		   String s=studentService.deleteStudentService(id);
		   
		   if(s.equals("Deleted")) {
			   return ResponseEntity.status(HttpStatusCode.valueOf(200)).body("Student Dleted Successfully");
		   }
		   else {
			   return ResponseEntity.status(HttpStatusCode.valueOf(404)).body("Student Not Exist By This Id");
		   }
	}
	
	
	@PutMapping("/api/updateStudent")
	public void updateStudent(@RequestBody StudentDto studentDto) {
		
	}
	

}
