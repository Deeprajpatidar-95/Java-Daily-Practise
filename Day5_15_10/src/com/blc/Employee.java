package com.blc;

public class Employee
{
	private int id;
	private String name;
	private double salary;
	
	public void setEmployeeData(int id, String name, double salary)
	{
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	public void calculateSalaryIncrement()
	{
		double inc=0;
		if(salary<50000)
		{
		     inc =salary*10/100;
			 salary = salary+inc;
		}
		else if(salary<=80000 && salary >=50000)
		{
		  inc = salary*7/100;
		  salary = salary+inc;
		}
		else
		{
			  inc= salary*5/100;
			 salary = salary+inc;
		}
		System.out.println("Salary increment amount :"+inc);
		System.out.println("Updated Salary :"+salary);
	}
	
	public String toString() {
		return "Employee Details : [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
}
