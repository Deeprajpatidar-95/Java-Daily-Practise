package com.deep.blc;

import java.util.Scanner;

public class Employee 
{
	int employeeNumer;
	String employeeName;
	double employeeSalary;
	
	public void setEmployee()
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter employee Number : ");
		employeeNumer = Integer.parseInt(sc.nextLine());
		System.out.println("Enter employee name : ");
		employeeName = sc.nextLine();
		System.out.println("Enter employee salary : ");
		employeeSalary = Double.parseDouble(sc.nextLine());
		sc.close();
	}
	
	public void getEmployeeData()
	{
		System.out.println("Employee number is "+employeeNumer);
		System.out.println("Employee name is "+employeeName);
		System.out.println("Employee salary is "+employeeSalary);
	}
}
