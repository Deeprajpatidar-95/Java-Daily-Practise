package com.blc;

public class Employee 
{
	private String firstName;
	private String lasttName;
	private int employeeId;
	private double salary;
	private int noOfProject;
	
	

	public Employee(String firstName, String lasttName, int employeeId, double salary, int noOfProject) 
	{
		super();
		this.firstName = firstName;
		this.lasttName = lasttName;
		this.employeeId = employeeId;
		this.salary = salary;
		this.noOfProject = noOfProject;
		
		if(noOfProject<=0)
		{
			System.err.println("Number of projects cannot be negative");
			System.exit(0);
		}
	}
	
	public void calculateSalary()
	{
		double total = 0.0;
		if(noOfProject>=5 && noOfProject<=10)
		{
			total = salary+5000;
		}
		else if(noOfProject>10 && noOfProject<=20)
		{
			total = salary+10000;
		}
		else
		{
			total = salary+15000;
		}
		
		System.out.println("Salary updated :"+total);
	}

	
	public String toString() {
		return "Employee [firstName=" + firstName + ", lasttName=" + lasttName + ", employeeId=" + employeeId
				+ ", salary=" + salary + ", noOfProject=" + noOfProject + "]";
	}
	
	
	
}
