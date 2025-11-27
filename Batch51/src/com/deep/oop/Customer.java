package com.deep.oop;

public class Customer 
{
	double balance = 10000;
	
	public void deposite(double amount)
	{
		if(amount<=0)
		{
			System.err.println("Invalid amount");
			System.exit(0);
		}
		balance = balance+amount;
		System.out.println("Balance after deposit : "+balance);
	}
	
	public void withdraw(double amount)
	{
		if(amount>balance)
		{
			System.err.println("Insufficient Balance");
			System.exit(0);
		}
		balance = balance-amount;
		System.out.println("Balance after Withdraw : "+balance);
	}
	
	public double checkBalance()
	{
		return balance;
	}
}
