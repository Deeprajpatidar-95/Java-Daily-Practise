package com.shallow_copy;

public class Student 
{
	private int rollNumber;
	private String name;
	private double marks;
	
	
	public Student(int rollNumber, String name, double marks)
	{
		this.rollNumber = rollNumber;
		this.name = name;
		this.marks = marks;
	}
	
	public void setRollNum(int rollNumber)
	{
		this.rollNumber = rollNumber;
	}
	
	public int getRollNum()
	{
		return rollNumber;
	}
	
	public void setName(String name)
	{
		this.name = name;
	}
	
	public String getName()
	{
		return name;
	}
	
	public void setMarks(double marks) {
		this.marks = marks;
	}
	
	public double getMarks()
	{
		return marks;
	}
	
	public String getGrade()
	{
		if(marks>=90)
		{
			return "A Grade";
		}
		else if(marks>=75 && marks<90)
		{
			return "B Grade";
		}
		else if(marks>=50 && marks<75)
		{
			return "C Grade";
		}
		else 
		{
			return "Fail";
		}
	}

	
	public String toString() {
		return "Student [rollNumber=" + rollNumber + ", name=" + name + ", marks=" + marks + "]";
	}
	
	
	
//	public void displayData()
//	{
//		System.out.println();
//		System.out.println("Before Modifing");
//		System.out.println("Student Roll Number is :"+rollNumber);
//		System.out.println("Student Name is :"+name);
//		System.out.println("Student Marks is :"+marks);
//	}
//	
//	public void display()
//	{
//		System.out.println();
//		System.out.println("after Modifing");
//		System.out.println("Student Roll Number is :"+rollNumber);
//		System.out.println("Student Name is :"+name);
//		System.out.println("Student Marks is :"+marks);
//	}
}
