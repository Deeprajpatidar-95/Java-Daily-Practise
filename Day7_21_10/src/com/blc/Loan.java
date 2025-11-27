package com.blc;

public class Loan 
{
	private double principal;
	private double interestRate;
	private int durationMonths;
	
	
	public Loan(double principal, double interestRate, int durationMonths)
	{
		if(principal<=0 || interestRate<=0 || durationMonths<=0)
		{
			System.err.println("Invalid Data");
			System.exit(0);
		}
		this.principal = principal;
		this.interestRate = interestRate;
		this.durationMonths = durationMonths;
	}
	
	
	public void displayData()
	{
		System.out.println();
		System.out.println("Principal is :"+principal);
		System.out.println("Interest Rate (Yearly %) : "+interestRate);
		System.out.println("Duration (month :"+durationMonths);
	}
}
