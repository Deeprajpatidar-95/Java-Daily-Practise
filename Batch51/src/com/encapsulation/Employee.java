package com.encapsulation;

public class Employee 
{
	private String name;
	private double salary;
	
	
	public Employee(String name, double salary) 
	{
		if(name==null || name.isBlank() || name.equals("null"))
		{
			System.err.println("Invalid Data");
			System.exit(0);
		}
		this.name = name;
		this.salary = salary;
	}

	
	public String toString() {
		return "Employee [name=" + name + ", salary=" + salary + "]";
	}
	
	public void setName(String name)
	{
		this.name = name;
	}
	
	public String getName()
	{
		return name;
	}
	
	public void setSalary(double salary)
	{
		if(salary<this.salary)
		{
			System.err.println("Invalid Data");
			System.exit(0);
		}
		this.salary = salary;
	}
	
	public double getSalary()
	{
		return salary;
	}
}
