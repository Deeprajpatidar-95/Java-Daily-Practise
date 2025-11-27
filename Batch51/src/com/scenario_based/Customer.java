package com.scenario_based;

public class Customer 
{
	private String custmoerName;
	private int creditPoints;
	
	public Customer(String custmoerName, int creditPoints)
	{
		this.custmoerName = custmoerName;
		this.creditPoints = creditPoints;
	}
	
	public int getCreditPoint()
	{
		return this.creditPoints;
	}
	
	public String toString()
	{
		return this.custmoerName;
	}
	
}
