package com.deep.blc;

public class Employee
{
	int employeeId;
	String employeeName;
	double employeeSalary;
	char employeeGrade;
	
	public void setEmployeeData(int id, String name, double salary)
	{
		employeeId = id;
		employeeName = name;
		employeeSalary = salary;
	}
	
	public char findGrade()
	{
		if(employeeSalary>=75000)
		{
			return 'A';
			
		}
		else if(employeeSalary>=50000)
		{
			return 'B';
		}
		else
		{
			return 'C';
		}
	}
	
	public void getEmployeeData()
	{
		System.out.println("Employee ID is : "+employeeId);
		System.out.println("Employee Name is : "+employeeName);
		System.out.println("Employee Salary is : "+employeeSalary);
		System.out.println("Employee Grade is : " +findGrade());
		
		System.out.println("-----------------------------------------");
		
	}
	
}
