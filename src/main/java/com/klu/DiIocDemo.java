package com.klu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.klu.model.Student;
@SpringBootApplication
public class DiIocDemo implements CommandLineRunner
{
	@Autowired
    Student s1;
	@Override
	public void run(String... args) throws Exception
	{
		s1.display();
		
	}
  
}
