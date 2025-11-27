package com.aggregation;

import java.util.Scanner;

public class AggregationDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a clg name :");
		String name  = sc.nextLine();
		
		System.out.print("Enter clg location");
		String location = sc.nextLine();
		
		College clg = new College(name, location);
		
		System.out.print("Enter student id :");
		int id = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter student name :");
		String nam = sc.nextLine();
		
		System.out.print("Enter student address :");
		String address = sc.nextLine();
		
		Student stu = new Student(id, nam, address, clg);
		System.out.println(stu);
		sc.close();
	}
}
