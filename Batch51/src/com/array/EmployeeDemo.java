package com.array;

import java.util.Scanner;

class Employee
{
	private int id;
	private String name;
	private double salary;
	
	public Employee(int id, String name, double salary)
	{
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	public double calculateBonus()
	{
		if(salary>50000)
		{
			return salary+(salary*10/100);
		}
		else
		{
			return salary+(salary*5/100);
		}
	}
	
	public void display()
	{
		System.out.println("");
		System.out.println("Employee ID is :"+id);
		System.out.println("Employee Name is :"+name);
		System.out.println("Original Salary is :"+salary);
	}
}


public class EmployeeDemo
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number of Employee :");
		int n = Integer.parseInt(sc.nextLine());
		
		Employee emp[] = new Employee[n];
		
		for(int i=0; i<emp.length; i++)
		{
			System.out.print("Enter Employee ID :");
			int id = Integer.parseInt(sc.nextLine());
			
			System.out.print("Enter Employee Name :");
			String name = sc.nextLine();
			
			System.out.print("Enter Employee Salary :");
			double salary = Double.parseDouble(sc.nextLine());
			System.out.println("");
			emp[i] = new Employee(id, name, salary);
			sc.close();
		}
		
		for(Employee em : emp)
		{
		
			em.display();
			System.out.println("Salary after Bonus :"+em.calculateBonus());
		}
		
	}
}
