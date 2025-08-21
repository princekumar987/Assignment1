package com.example.test.dto;

import java.util.List;

import lombok.Data;

@Data
public class StudentDto {
	
	private String name;
	private int age;
	private ClassDto classDto;
	private List<FacultyDto> facultyDto;

}


