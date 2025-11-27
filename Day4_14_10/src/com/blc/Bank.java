package com.blc;

public class Bank 
{
	private String customerName;
	private int accountNumber;
	private double currentBalance;
	static String bankName = "SBI";
	static String bankAddress = "Khargone M.P.";
	static String bankIFSCCode = "SBIN0021959";
	
	public void setCustomerDetails(int accNumber, String cName, double cBalance)
	{
		if(cBalance<=0)
		{
			System.out.println("Balance cannot be negative or zero..");
			System.exit(0);
		}
		customerName = cName;
		accountNumber = accNumber;
		currentBalance = cBalance;
	}
	
	public void withdraw(double amount)
	{
		if(amount>currentBalance)
		{
			System.err.println("You have Insufficient Balance!!");
			System.exit(0);
		}
		else {
			currentBalance = currentBalance-amount;
			System.out.println("Withdrawal successful! :"+amount+ " debited");
			System.out.println("Your current balance is :"+currentBalance);
		}
	}
	
	public void deposit(double amount)
	{
		if(amount<=0)
		{
			System.err.println("Deposit amount should be greater than zero!!!");
			System.exit(0);
		}
		else {
			currentBalance = currentBalance+amount;
			System.out.println("Deposit Successful! :"+amount+ " credited.");
			System.out.println("Your current balance is :"+currentBalance);
		}
	}
	
	public double getCurrentBalance()
	{
		return currentBalance;
	}
	
	public String toString() {
		return "Bank [customerName=" + customerName + ", accountNumber=" + accountNumber + ", currentBalance="
				+ currentBalance + "]";
	}
	
}
