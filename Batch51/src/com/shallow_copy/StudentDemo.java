package com.shallow_copy;

import java.util.Scanner;

public class StudentDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter student roll :");
		int rollNumber = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter student name :");
		String name = sc.nextLine();
		
		System.out.print("Enter student marks :");
		double marks = Double.parseDouble(sc.nextLine());
		
		Student s1 = new Student(rollNumber, name, marks);
//		s1.displayData();
		System.out.println(s1);
		System.out.println("Grade :"+s1.getGrade());
		
		Student s2 = s1;
		System.out.print("Enter student roll :");
		int rollNum = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter student name :");
		String name1 = sc.nextLine();
		
		System.out.print("Enter student marks :");
		double mark = Double.parseDouble(sc.nextLine());
		
		s2.setName(name1);
		s2.setRollNum(rollNum);
		s2.setMarks(mark);
		
		System.out.println(s2);
		System.out.println("Grade :"+s1.getGrade());
		System.out.println(s1);
		System.out.println("Grade :"+s1.getGrade());
		
//		s2.display();
//		s1.displayData();
		sc.close();
		
	}
}


/*
  Description:

Create a class Student (Business Logic Class)

Non-static Fields:

rollNumber : private int

name : private String

marks : private double

Constructor:

Parameterized constructor to initialize all fields.

Methods:

Create setter and getter methods for all fields.

Create a method getGrade() that returns grade based on marks:

If marks >= 90 → return "A Grade"

If marks >= 75 && marks < 90 → return "B Grade"

If marks >= 50 && marks < 75 → return "C Grade"

Else → return "Fail"

Override toString() method to print student details with grade.

Execution Logic (StudentDemo):

Take input for roll number, name, and marks using Scanner.

Create an object s1 of Student.

Create another object s2 as a shallow copy of s1.

Print both student details (before modification).

Modify marks of s2.

Print both again — show that both objects change since it’s a shallow copy.

✅ Expected Output:
Enter Roll Number : 101
Enter Student Name : Riya
Enter Marks : 80

Before modifying marks:
Student 1 Details : Roll = 101, Name = Riya, Marks = 80.0, Grade = B Grade
Student 2 Details : Roll = 101, Name = Riya, Marks = 80.0, Grade = B Grade

After modifying marks of Student 2:
Student 1 Details : Roll = 101, Name = Riya, Marks = 95.0, Grade = A Grade
Student 2 Details : Roll = 101, Name = Riya, Marks = 95.0, Grade = A Grade

 */















