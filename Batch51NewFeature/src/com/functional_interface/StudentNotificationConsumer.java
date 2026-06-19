package com.functional_interface;

import java.util.function.Consumer;

record Student1(Integer id, String name, String course)
{
	
}

public class StudentNotificationConsumer 
{	
	public static void main(String[] args) 
	{
		int num = Integer.parseInt(IO.readln("Enter number of Students : "));
		for(int i=1; i<=num; i++)
		{
			IO.println("Enter deatils for Student "+i);
			int id = Integer.parseInt(IO.readln("Enter Id : "));
			String name = IO.readln("Enter Name : ");
			String course = IO.readln("Enter Course : ");
			Student1 student = new Student1(id, name, course);
			Consumer<Student1> stu = (msg) -> IO.println("Hello "+msg.name()+"! Welcome to the "+msg.course()+" Course.");
			stu.accept(student);
		}
		
	}
}

/*
 * -------------
Develop a scenario based program by using Functional interface to provide the notification to the student on successful registration on a particular course.

Coding Requirement :
---------------------
Take a record Student
Components :
id : Integer
name : String
course : String

Take an ELC class StudentNotification with main method where :

Create a Consumer<Student> to write a welcome notification message.[see the Test cases for more details]

Take IO class for taking the input i.e. number of students [see Test Cases], Inside the loop take Student object and with the help of Consumer<T>, register the student in 
a particular course using notification message.

Test Cases :
------------
Test Case 01 :
--------------
Enter number of students: 3

Enter details for Student 1:
Enter ID: 101
Enter Name: Ravishankar
Enter Course: Java
Hello Ravishankar! Welcome to the Java course.

Enter details for Student 2:
Enter ID: 102
Enter Name: Rohan
Enter Course: Advanced Java
Hello Rohan! Welcome to the Advanced Java course.

Enter details for Student 3:
Enter ID: 103
Enter Name: Elina
Enter Course: Spring Boot
Hello Elina! Welcome to the Spring Boot course.
 */


