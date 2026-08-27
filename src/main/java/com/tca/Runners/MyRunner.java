package com.tca.Runners;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.tca.entity.Gender;
import com.tca.entity.Student;
import com.tca.service.StudentService;

@Component
public class MyRunner implements ApplicationRunner 
{
	private static void printStudents(List<Student> students)
	{
		for(Student s : students)
		{
			System.out.println("Roll no:"+s.getRno());
			System.out.println("Name:"+s.getName());
			System.out.println("Per:"+s.getPer());
			System.out.println("Gender:"+s.getGender());
			System.out.println("Birth_Date:"+s.getBirthDate());
			
			System.out.println("-".repeat(50));
		}
	}

	@Autowired
	private StudentService service;
	
	@Override
	public void run(ApplicationArguments args) throws Exception 
	{

/*
  	    //1.Save code
		//LocalDate d = LocalDate.now(); // Current Date
		//LocalDate d2 = LocalDate.of(2026,01,15); // 15-01-2026
		
		Student s = new Student(101,"AAA", 60.0, Gender.MALE, LocalDate.now());
		Student s1 = new Student(104,"DDD", 90.0, Gender.MALE, LocalDate.of(2026,02,12));
		service.saveStudent(s);
		service.saveStudent(s1);
*/

/*
		//2.Update

		Student s = new Student(101,"AAA",60.0,Gender.MALE,LocalDate.now());
		
		
		s.setPer(84.21);
		s.setName("Prasad");
		
		service.updateStudent(s);
		
		System.out.println("Student Data is Saved Succesfully ... =>" + s );
*/

/*	
		//3.Fetch By Id

    	Integer id = 109;

    	Optional<Student> ob = service.fetchById(id);

    	if(ob.isPresent())
    	{
        	Student s = ob.get();
        	MyRunner.printStudents(List.of(s));
    	}
    	else
    	{
        	System.out.println("No data Found!!");
    	}
*/
		
	

/*		
		//4.Fetch All Student
		
		List<Student> studentsList = service.fetchAllStudent();
		
		if(studentsList.isEmpty()) {
			System.out.println("No Student is present");
		}else {
			System.out.println("*********************Student Information**********************");
			MyRunner.printStudents(studentsList);
		}
*/		
	
/*		
		//5.deleteById
		if(service.deleteStudent(108)){
			System.out.println("Record is deleted !!!");
		}else {
			System.out.println("Record is not found!!");
		}
*/

/*		
		//6.SaveAll
		
		Student s1 = new Student(105,"AAA",75.40,Gender.MALE,LocalDate.of(2026, 8, 25));
		Student s2 = new Student(106,"BBB",77.95,Gender.FEMALE,LocalDate.of(2026, 8, 25));
		Student s3 = new Student(107,"CCC",76.71,Gender.MALE,LocalDate.of(2026, 8, 24));
		Student s4 = new Student(108,"DDD",88.46,Gender.FEMALE,LocalDate.now());
		
		List<Student> students = List.of(s1, s2, s3, s4);
		
		
		List<Student> updated = service.saveAll(students);
		MyRunner.printStudents(updated);
*/

/*		
		//7.Count
		

		long count = service.countStudents();
		
		System.out.println("Total Students:"+count);

*/
		
/*
		//8.Delete All Students

		
		service.deleteStudentsALL();
		
		System.out.println("All Students Data is deleted ");
		
		long count = service.countStudents();
		System.out.println("No.of Students:"+count);
*/

/*		
		//9.DeleteAllStudentsById
		
		List<Integer> ids = List.of(105,106,107); 
		
		service.deleteAllStudentById(ids);
		
		System.out.println("Selected Students are deleted");
*/
		
/*		
		//10.FindAllStudentsById
		
		List<Integer> ids = List.of(101,102,108); 
		
		List<Student> students =service.fetchStudentsByIds(ids);
		
		MyRunner.printStudents(students);
*/

/*		
		//11.ExistStudent
		if(service.existsStudent(109))
		{
			System.out.println("Student exists!!");
			
		}else {
			System.out.println("Student does not exist!!");
		}
*/		
	
	}

}
