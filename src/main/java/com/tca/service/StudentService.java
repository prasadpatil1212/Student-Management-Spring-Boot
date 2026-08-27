package com.tca.service;

import java.util.List;
import java.util.Optional;

import com.tca.entity.Student;

public interface StudentService 
{
	public Student saveStudent(Student student);  
	
	public Student updateStudent(Student student);
	
	public Student saveOrUpdateStudent(Student student);
	
	public Optional<Student> fetchById(Integer rno);
	
	public List<Student> fetchAllStudent();
	
	public boolean deleteStudent(Integer rno);
	
	public List<Student> saveAll(List<Student> students);
	
	public long countStudents();
	
	public void deleteStudentsALL();
	
	public void deleteAllStudentById(List<Integer> ids);
	
	public List<Student> fetchStudentsByIds(List<Integer> ids);
	
	public boolean existsStudent(Integer id);
	
}
