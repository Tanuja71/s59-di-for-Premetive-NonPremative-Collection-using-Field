package com.klu.model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.klu.service.Course;

@Component
public class Student
{
	@Autowired
	Course c1;
	@Value("1234")
    int sid;
	@Value("Anu")
    String sname;
	@Value("female")
    String gender;
	@Value("1234567890")
    Long phno;
	@Value("98.56")
    float marks;
	@Value("True")
    boolean active;
	@Value("35")
    short age;
	@Value("#{'C-language,java,python'.split(',')}")
    List<String> fsubjects;
	public void display()
	{
		System.out.println("Student Details Are: ");
		System.out.println("ID:"+sid);
		System.out.println("Name:"+sname);
		System.out.println("Gender:"+gender);
		System.out.println("Phone Number:"+phno);
		System.out.println("Marks :"+marks);
		System.out.println("Student Status:"+active);
		System.out.println("Age:"+age);
		System.out.println("Intrested Subjects:"+fsubjects);
		System.out.println("Course is:"+c1.getCourseName());
	}
}
