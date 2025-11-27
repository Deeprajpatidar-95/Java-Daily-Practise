package com.deep_copy;

public class BankAccount 
{
	private int accNum;
	private String name;
	private double balance;
	
	
	public BankAccount()
	{
		
	}
	
	public BankAccount(int accNum, String name, double balance)
	{
		this.accNum = accNum;
		this.name = name;
		this.balance = balance;
	}
	
	public void setAccNum(int accNum)
	{
		this.accNum = accNum;
	}
	
	public int getAccNum()
	{
		return accNum;
	}
	
	public void setName(String name)
	{
		this.name = name;
	}
	
	public String getName()
	{
		return name;
	}
	
	public void SetBalance(double balance)
	{
		this.balance = balance;
	}
	
	public double getBalance()
	{
		return balance;
	}
	
	public double calculateInterest()
	{
		if(balance>=100000)
		{
			return balance*7/100;
		}
		else if(balance>=50000 && balance<100000)
		{
			return balance*5/100;
		}
		else
		{
			return balance*3/100;
		}
	}

	
	public void display()
	{
		
		System.out.println("Account Number is :"+accNum);
		System.out.println("Account Holder name is :"+name);
		System.out.println("Account Balance is :"+balance);
	}
		
}
