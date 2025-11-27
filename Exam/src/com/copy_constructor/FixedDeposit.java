package com.copy_constructor;

public class FixedDeposit 
{
	private String name;
	private double depositAmount;
	private double durationInYear;
	private double interestRate;
	private double maturityAmount;
	
	public FixedDeposit(String name, double depositAmount, double durationInYear)
	{
		this.name = name;
		this.depositAmount = depositAmount;
		this.durationInYear = durationInYear;
		if(durationInYear<=1)
		{
			this.interestRate = 5;
		}
		else if(durationInYear>1 && durationInYear<=3)
		{
			this.interestRate = 6.5;
		}
		else
		{
			this.interestRate = 7.5;
		}
	}
	
	public FixedDeposit(FixedDeposit deposit)
	{
		this.name = deposit.name;
		this.depositAmount = deposit.depositAmount;
		this.durationInYear = deposit.durationInYear;
		this.interestRate = deposit.interestRate;
		this.maturityAmount = deposit.maturityAmount;
	}
	
	public double calculateInterest()
	{
		return (depositAmount*interestRate*durationInYear)/100;
	}
	
	public double getMaturityAmount()
	{
		return (double)depositAmount+calculateInterest();
	}
	
	public void display()
	{
		System.out.println("Depositor Name :"+name);
		System.out.println("Deposit Amount :"+depositAmount);
		System.out.println("Duration (in years) :"+durationInYear);
		System.out.println("Interest Rate : "+interestRate+"%");
	}
}
