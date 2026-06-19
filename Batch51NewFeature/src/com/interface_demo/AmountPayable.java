package com.interface_demo;

interface Payable
{
	public void pay(double amount);
}


public class AmountPayable
{
	public static void main(String[] args) 
	{
		Payable employee = new Payable() {
			
			@Override
			public void pay(double amount) 
			{
				IO.println("Amount payed by employeee :"+amount);
			}
		}; 
		employee.pay(2000);
		
		Payable contractor = new Payable() {
			
			@Override
			public void pay(double amount) 
			{
				IO.println("Amount payed by Contractor :"+amount);
			}
		};
		contractor.pay(3000);
	}
}





/*
 * Write a program to implement an interface Payable with method pay() using amount to pay.

Two classes Employee and Contractor implement it using anonymous inner class.
 */







