package com.shallow_copy;

public class Bank 
{
	private int accNum;
	private String holderName;
	private double balance;
	
	public Bank(int accNum, String holderName, double balance)
	{
		this.accNum = accNum;
		this.holderName = holderName;
		this.balance = balance;
	}

	public int getAccNum() 
	{
		return accNum;
	}

	public void setAccNum(int accNum) 
	{
		this.accNum = accNum;
	}

	public String getHolderName() 
	{
		return holderName;
	}

	public void setHolderName(String holderName)
	{
		this.holderName = holderName;
	}

	public double getBalance() 
	{
		return balance;
	}

	public void setBalance(double balance) 
	{
		this.balance = balance;
	}
	
	public String getAccountType()
	{
		if(balance>=100000)
		{
			return "Premium Account";
		}
		else if(balance>=50000)
		{
			return "Regular Account";
		}
		else
		{
			return "Basic Account";
		}
	}
	
	public void deposite(double amount)
	{
		this.balance = balance+amount;
	}
	public void withdraw(double amount)
	{
		this.balance = balance-amount;
	}
	
	public void displayData()
	{
		System.out.println();
		System.out.println("Original Account Details :");
		System.out.println("Account Numbe is :"+accNum);
		System.out.println("Account Holder Name :"+holderName);
		System.out.println("Account balance :"+balance);
	}
	
}
