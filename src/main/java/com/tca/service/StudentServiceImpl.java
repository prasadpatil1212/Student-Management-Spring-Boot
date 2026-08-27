package com.tca.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

import com.tca.entity.Student;
import com.tca.repository.StudentRepository;

@Service("studentService")
public class StudentServiceImpl implements StudentService{
	
	
	private StudentRepository repo;
	
	 public StudentServiceImpl(StudentRepository repo) {
	        this.repo = repo;
	 }
	
	 @Override
	 public Student saveStudent(Student student) {
		
		Student s = repo.save(student);
		
		return s;
	}

	@Override
	public Student updateStudent(Student student) {
		
		Student s = repo.save(student);
		
		return s;
		
	}
	
	@Override
	public Student saveOrUpdateStudent(Student student) {
		
		Student s = repo.save(student);
		
		return s;
		
	}

	@Override
	public Optional<Student> fetchById(Integer rno) {
		
		return repo.findById(rno);
		
		
	}

	@Override
	public List<Student> fetchAllStudent() {
		return (List<Student>)repo.findAll();
	}

	@Override
	public boolean deleteStudent(Integer rno) {
		if(repo.existsById(rno)) {
			repo.deleteById(rno);
			return true;
		}else {
			return false;
		}
	}

	@Override
	public List<Student> saveAll(List<Student> students) {
		return (List<Student>)repo.saveAll(students);
	}

	@Override
	public long countStudents() {
		
		return repo.count();
	}

	@Override
	public void  deleteStudentsALL() {
		repo.deleteAll();
	}

	@Override
	public void deleteAllStudentById(List<Integer> ids) {
		
		repo.deleteAllById(ids);
		
	}

	@Override
	public List<Student> fetchStudentsByIds(List<Integer> ids) {
		return (List<Student>)repo.findAllById(ids);
	}

	@Override
	public boolean existsStudent(Integer id) {
		return repo.existsById(id);
	}
	
}
