package com.inheritance;

class Employee
{
	protected double salary = 70000;
}

class Developer extends Employee
{
	protected double salary = 90000;
	
	public void getSalary()
	{
		System.out.println("Employee Salary is :"+super.salary);
		System.out.println("Developer Salary is :"+this.salary);
	}
}


public class VariableHiding 
{
	public static void main(String[] args) 
	{
		Developer developer = new Developer();
		developer.getSalary();
	}
}
