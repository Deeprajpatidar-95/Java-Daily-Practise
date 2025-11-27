package com.this_keyword;

public class Customer 
{
	private int id;
	private String name;
	private double salary;
	
	public void setCustmerData(int id, String name, double salary)
	{
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	public void getCustmerData()
	{
		System.out.println("Customer ID :"+this.id);
		System.out.println("Customer Name :"+this.name);
		System.out.println("Customer Salary :"+this.salary);
	}
}
