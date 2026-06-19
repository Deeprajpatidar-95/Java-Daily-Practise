package com.method_overriding;

import java.util.Scanner;

class Employee
{
	protected int id;
	protected String name;
	
	Employee(int id, String name)
	{
		this.id = id;
		this.name = name;
	}
	
	public double calculateSalary()
	{
		return 0.0;
	}
}

class FullTimeEmployee extends Employee
{
	protected double salary;
	
	 FullTimeEmployee(int id, String name, double salary)
	 {
		 super(id, name);
		 if(id<=0)
		 {
			 System.err.println("ID must be positive ");
			 System.exit(0);
		 }
		 else if(name.isEmpty())
		 {
			 System.err.println("Name can't be Empty");
			 System.exit(0);
		 }
		 else if(salary<=0)
		 {
			 System.err.println("Salary can't be negative!!!");
			 System.exit(0);
		 }
		 this.salary = salary;
		 
	 }
	 
	 public double calculateSalary()
	 {
		 return this.salary;
	 }
}

class PartTimeEmployee extends Employee
{
	protected double hourlyRate;
	protected int hoursWorked;
	
	 PartTimeEmployee(int id, String name, double hourlyRate, int hoursWorked)
	 {
		 super(id, name);
		 if(id<=0)
		 {
			 System.err.println("ID must be positive ");
			 System.exit(0);
		 }
		 else if(name.isEmpty())
		 {
			 System.err.println("Name can't be Empty");
			 System.exit(0);
		 }
		 else if( hourlyRate<=0)
		 {
			 System.err.println("Employee hourly rate can't be zero OR Negative");
			 System.exit(0);
		 }
		 else if(hoursWorked<=0)
		 {
			 System.err.println("Employee hours of work can't be Negative");
			 System.exit(0);
		 }
		 this.hourlyRate = hourlyRate;
		 this.hoursWorked = hoursWorked;
	 }
	 
	 public double calculateSalary()
	 {
		 return hourlyRate*hoursWorked;
	 }
}

public class EmployeeSalary
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("****Salary Calcualtion Menu****");
		
		System.out.println("1) FullTime Employees");
		System.out.println("2) PartTime Employees");
		
		System.out.println("Enter choice");
		int choice = Integer.parseInt(sc.nextLine());
		
		switch(choice)
		{
		case 1:
		{
			System.out.println("Enter FullTime Employee ID :");
			int id = Integer.parseInt(sc.nextLine());
			
			System.out.println("Enter FullTime Employee Name :");
			String name = sc.nextLine();
			
			System.out.println("Enter FullTime Employee Salary :");
			double salary = Double.parseDouble(sc.nextLine());
			
			FullTimeEmployee full = new FullTimeEmployee(id, name, salary);
			System.out.println("Scott Salary is "+full.calculateSalary());
			break;
		}
		case 2: 
		{
			System.out.println("Enter PartTime Employee ID :");
			int id = Integer.parseInt(sc.nextLine());
			
			System.out.println("Enter PartTime Employee Name :");
			String name = sc.nextLine();
			
			System.out.println("Enter your Hourly Rate :");
			double hourlyRate = Double.parseDouble(sc.nextLine());
			
			System.out.println("Enter your  total works hour in the month :");
			int hoursWorked = Integer.parseInt(sc.nextLine());
			
			PartTimeEmployee part = new PartTimeEmployee(id, name, hourlyRate, hoursWorked);
			System.out.println("Alen Salary is :"+ part.calculateSalary());
			break;
		}
		default : System.out.println("Invalid Choice");
		}
		sc.close();
	}

}















