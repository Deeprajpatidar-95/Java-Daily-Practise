package com.elc;

import java.util.Scanner;

import com.blc.Employee;

public class EmployeeDemo 
{
	public static void main(String[] args)
	{
		Employee Deep = new Employee();
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Employee ID :");
		int id = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Employee Name :");
		String name = sc.nextLine();
		
		System.out.print("Enter Employee Salary :");
		double salary = Double.parseDouble(sc.nextLine());
		
		Deep.setEmployeeData(id, name, salary);
		
		System.out.println("----------Employeee Information----------");
		System.out.println(Deep);
		
		System.out.println("----------Salary Increment Deatils----------");
		Deep.calculateSalaryIncrement();
		sc.close();
	}
}
