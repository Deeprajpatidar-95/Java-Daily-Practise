package com.elc;

import java.util.Scanner;

import com.blc.Employee;

public class EmployeeDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Employee First Name :");
		String fname = sc.nextLine();
		
		System.out.print("Enter Employee Last Name :");
		String lname = sc.nextLine();
		
		System.out.print("Enter Employee ID :");
		int id = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Employee Salary :");
		double salary = Double.parseDouble(sc.nextLine());
		
		System.out.print("Enter No of Projects :");
		int noOfProject = Integer.parseInt(sc.nextLine());
		
		Employee Deep = new Employee(fname, lname, id, salary, noOfProject);
		System.out.println(Deep);
		Deep.calculateSalary();
		sc.close();
	}
}
