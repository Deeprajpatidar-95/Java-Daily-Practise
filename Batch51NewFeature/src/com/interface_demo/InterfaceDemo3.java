package com.interface_demo;

interface Bank
{
	public void deposit(double amount);
	public void withdraw(double amount);
}

class SBI implements Bank
{
	protected double balance = 10000;
	
	public void deposit(double amount)
	{
		if(amount<=0)
		{
			System.err.println("Amount cannot be 0 or negative");
			System.exit(0);
		}
		this.balance = this.balance+amount;
		System.out.println("Amount after deposite :"+this.balance);
	}
	
	public void withdraw(double amount)
	{
		if(amount>this.balance)
		{
			System.err.println("Sorry!!! Insufficent Balance");
			System.exit(0);
		}
		this.balance = this.balance-amount;
		System.out.println("Amount after withdraw :"+this.balance);
	}
}

public class InterfaceDemo3 
{
	public static void main(String[] args) 
	{
		Bank bank = new SBI();
		bank.deposit(15000);
		bank.withdraw(10000);
	}
}






