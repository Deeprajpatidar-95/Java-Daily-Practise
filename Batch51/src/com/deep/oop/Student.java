package com.deep.oop;

public class Student 
{
	int rollNumber;
	String studentName;
	String studentAddress;
	static String collegeName = "NIT";
	static String courseName = "JAVA";
	
	public void setStudentData(int roll, String name, String addr)
	{
		rollNumber = roll;
		studentName = name;
		studentAddress = addr;
	}
	
	public void getStudentData()
	{
		System.out.println("Student Roll Number is : "+rollNumber);
		System.out.println("Student Name is : "+studentName);
		System.out.println("Student Address is : "+studentAddress);
		System.out.println("Student College name is  : "+collegeName);
		System.out.println("Student Course is : "+courseName);
		
		
		System.out.println("----------------------------");
	}
}
