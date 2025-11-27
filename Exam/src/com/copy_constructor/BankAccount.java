package com.copy_constructor;

public class BankAccount 
{
	private String accountHolderName;
	private double principalAmount;
	private double timeInMonths;
	private double interestRate;
	private double finalAmount;
	
	public BankAccount(String accountHolderName, double principalAmount, double timeInMonths)
	{
		this.accountHolderName = accountHolderName;
		this.principalAmount = principalAmount;
		this.timeInMonths = timeInMonths;
		if(timeInMonths<=1)
		{
			this.interestRate = 20;
		}
		else if(timeInMonths>1 && timeInMonths<=3)
		{
			this.interestRate = 22;
		}
		else
		{
			this.interestRate = 25;
		}
	}
	
	public void setInterestRate(double interestRate)
	{
		this.interestRate = interestRate;
	}
	
	public double getInterestRate()
	{
		return interestRate;
	}
	
	public BankAccount(BankAccount bank)
	{
		this.accountHolderName = bank.accountHolderName;
		this.principalAmount = bank.principalAmount;
		this.timeInMonths = bank.timeInMonths;
		this.interestRate = bank.interestRate;
		this.finalAmount = bank.finalAmount;
	}
	
	public double calculateInterest()
	{
		return (principalAmount*interestRate*timeInMonths)/100;
	}
	
	public double getFinalAmount()
	{
		return principalAmount+calculateInterest();
	}
	
	public void display()
	{
		System.out.println("Account Holder Name : "+accountHolderName);
		System.out.println("Principal Amount : "+principalAmount);
		System.out.println("Time (in months) : "+timeInMonths);
		System.out.println("Interest Rate : "+interestRate+"%");
	}
}
