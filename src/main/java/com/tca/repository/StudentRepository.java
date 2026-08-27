package com.tca.repository;

import org.springframework.data.repository.CrudRepository;

import com.tca.entity.Student;

//No @Repository needed -- CrudRepository hierarchy makes it optional 

public interface StudentRepository extends CrudRepository<Student, Integer> 
{
	
}
