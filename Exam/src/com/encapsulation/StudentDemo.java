package com.encapsulation;

import java.util.Scanner;

class Student
{
	private String name;
	private double attendence;
	private double examMarks;
	private double labPerfor;
	private double dailyTask;
	
	
	public Student(String name, double attendence, double examMarks, double labPerfor, double dailyTask) 
	{
		super();
		this.name = name;
		this.attendence = attendence;
		this.examMarks = examMarks;
		this.labPerfor = labPerfor;
		this.dailyTask = dailyTask;
	}
	
	
	
	public double calculatePer()
	{
		return (attendence+examMarks+labPerfor+dailyTask)/4;
	}
	
	public String calculateGrade()
	{
		double total = calculatePer();
		if(total>=90)
		{
			return "A+";
		}
		else if(total>=80)
		{
			return "A";
		}
		else if(total>=70)
		{
			return "B";
		}
		else if(total>=60)
		{
			return "C";
		}
		else
		{
			return "Fail";
		}
	}
	
	public String promotion()
	{
		double promo = calculatePer();
		if(promo>60)
		{
			return "Eligible";
		}
		else
		{
			return "Not Eligible";
		}
	}



	@Override
	public String toString() 
	{
		return "Student [name=" + name + ", attendence=" + attendence + ", examMarks=" + examMarks + ", labPerfor="
				+ labPerfor + ", dailyTask=" + dailyTask + "]";
	}
	
}

public class StudentDemo 
{
	public static void main(String[] args) 
	{
	Scanner sc =new Scanner(System.in);
	System.out.println("Enter Student Name :");
	String name = sc.nextLine();
	System.out.println("Enter Attendence :");
	double attendence = Double.parseDouble(sc.nextLine());
	System.out.println("Enter Exam Marks :");
	double examMarks = Double.parseDouble(sc.nextLine());
	System.out.println("Enter Lab Perform :");
	double labPerfor = Double.parseDouble(sc.nextLine());
	System.out.println("Enter daily Task :");
	double dailyTask = Double.parseDouble(sc.nextLine());
	
	Student s1 = new Student(name, attendence, examMarks, labPerfor, dailyTask);
	System.out.println(s1);
	System.out.println(s1.calculatePer());
	System.out.println(s1.calculateGrade());
	System.out.println(s1.promotion());
	sc.close();
	}
}
