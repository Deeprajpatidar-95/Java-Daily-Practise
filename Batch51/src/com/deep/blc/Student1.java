package com.deep.blc;

import java.util.Scanner;

public class Student1 
{
	int roll;
	String name;
	double fees;
	char grade;
	
	public void setStudentData()
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Student roll number :");
		roll = Integer.parseInt(sc.nextLine());
		System.out.print("Enter Student name :");
		name = sc.nextLine();
		System.out.print("Enter Student fees :");
		fees = Double.parseDouble(sc.nextLine());
		System.out.print("Enter Student grade :");
		grade = sc.next().charAt(0);
		sc.close();
	}
	
	public void getStudentData() 
	{
		System.out.println("Student roll number is : "+roll);
		System.out.println("Student Name is : "+name);
		System.out.println("Student fees is : "+fees);
		System.out.println("Student grade is : "+grade);
	}
}
