package com.example.test.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.test.dto.StudentDto;
import com.example.test.entity.ClassEntity;
import com.example.test.entity.FacultyEntity;
import com.example.test.entity.StudentEntity;
import com.example.test.repository.StudentRepository;

@Service
public class StudentService {
	
	  
	  @Autowired
	  private StudentRepository studentRepository;
	
	
	  public StudentEntity insertService(StudentDto studentDto) {
		  
		  StudentEntity studentEntity=new StudentEntity();
		  studentEntity.setName(studentDto.getName());
		  studentEntity.setAge(studentDto.getAge());
		  
		  ClassEntity classEntity=new ClassEntity();
		  classEntity.setClassName(studentDto.getClassDto().getClassName());
		  studentEntity.setClassEntity(classEntity);
		  
		  List<FacultyEntity>facultyEntities=new ArrayList<>();
		  
		  for(int i=0;i<studentDto.getFacultyDto().size();i++) {
			  FacultyEntity f=new FacultyEntity();
			  f.setFacultyName(studentDto.getFacultyDto().get(i).getFacultyName());
			  facultyEntities.add(f);
		  }
		  
		  studentEntity.setFacultyEntities(facultyEntities);
		  
		  return studentRepository.save(studentEntity); 
		  
	  }


	public List<StudentEntity> getAllStudentService() {
		
		return studentRepository.findAll();
		
	}


	public String deleteStudentService(int id) {
		
		if(studentRepository.existsById(id)) {
		     studentRepository.deleteById(id);
		     return "Deleted";
	     } 
		else {
		 
		     return "Deleted";
		}
		
	}
	
	public void updateStudentService() {
		studentRepository.
	}

}
