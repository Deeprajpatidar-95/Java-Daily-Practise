package com.final_keyword;

class Student
{
	private final int rollNumber;
	private final String studentName;
	
	
	public Student(int rollNumber, String studentName) 
	{
		super();
		this.rollNumber = rollNumber;
		this.studentName = studentName;
	}
	
	public String toString()
	{
		return "Roll is : "+this.rollNumber+" Name is : "+this.studentName+"";
	}
}

public class FinalVariable2 
{
	public static void main(String[] args) 
	{
		final Student s = new Student(111, "Deep");
		IO.println(s);
		
//		s = new Student(222, "Aman"); // invalid
//		IO.println(s);
	}  
}
