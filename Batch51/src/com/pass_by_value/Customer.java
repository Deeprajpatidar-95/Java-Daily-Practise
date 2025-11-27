package com.pass_by_value;

public class Customer 
{
	private double bill;
	
	
	public Customer(double bill)
	{
		this.bill = bill;
	}
	
	public void setBill(double bill)
	{
		this.bill = bill;
	}
	
	public double getBill()
	{
		return bill;
	}
}
