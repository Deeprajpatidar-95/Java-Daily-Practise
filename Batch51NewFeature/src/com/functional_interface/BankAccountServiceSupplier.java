package com.functional_interface;

import java.util.function.Supplier;

record BankAccount(Long accountNumber, String holderName, String accountType, Double balance, Boolean isActive)
{
	
}

public class BankAccountServiceSupplier 
{
	public static void main(String[] args) 
	{
		long accountNum = Long.parseLong(IO.readln("Enter Account number : "));
		String holderName = IO.readln("Enter Holder Name : ");
		String accountType = IO.readln("Enter Account Type : ");
		double balance = Double.parseDouble(IO.readln("Enter Balance : "));
		boolean isActive = Boolean.parseBoolean(IO.readln("Enter Active Status : "));
		String choice = IO.readln("Enter your choice : ");
		
		Supplier<BankAccount> account = null;
		switch (choice.toLowerCase())
		{
		case "savings" -> 
		{
			account = () -> new BankAccount(accountNum, holderName, accountType, balance, isActive);
		}
		case "salary" -> 
		{
			account = () -> new BankAccount(accountNum, holderName, accountType, balance, isActive);
		}
		case "current" ->
		{
			account= () -> new BankAccount(accountNum, holderName, accountType, balance, isActive);
		}
		default ->
		{
			IO.println("Invalid Choice");
		}
		}
		processAccount(account);
	}
	public static void processAccount(Supplier<BankAccount> supplier)
	{
		 BankAccount acc = supplier.get();
		 
		 IO.println("Account Number : "+acc.accountNumber());
		 IO.println("Holder Name : "+acc.holderName());
		 IO.println("Account Type : "+acc.accountType());
		 IO.println("Balance : "+acc.balance());
		 IO.println("Active Status : "+acc.isActive());
		 
		 if(acc.balance()>500000 && !acc.accountType().equalsIgnoreCase("Salary") && acc.isActive())
		 {
			 IO.println("Loan Eligibility : Eligible");
		 }
		 else
		 {
			 IO.println("Loan Eligibility : Not Eligible");
		 }
		 
		 if(acc.balance()>1000000 && acc.accountType().equalsIgnoreCase("Savings"))
		 {
			 IO.println("Premium Service : Eligible");
		 }
		 else
		 {
			 IO.println("Premium Service : Not Eligible");
		 }
		 
		 IO.println("-----------------------------------------------------------");
	}
}

/*
 * Supplier Functional Interface – Difficult Practice Question (ONLY QUESTION)

Create a Java program using the Supplier functional interface to simulate a Bank Account Data Generator.

📌 Problem Statement

Create a record named BankAccount with the following components:

accountNumber : Long

holderName : String

accountType : String

balance : Double

isActive : Boolean

Create a class named BankAccountService.

Define a method in BankAccountService:

public static void processAccount(Supplier<BankAccount> supplier)


This method should:

Obtain a BankAccount object using the supplier

Display all account details

Check and display:

If account is eligible for loan
(balance ≥ 5,00,000 AND accountType ≠ "Salary" AND isActive = true)

If account is eligible for premium services
(balance ≥ 10,00,000 AND accountType = "Savings")

In the main method:

Create three different Supplier<BankAccount> implementations:

One supplier generates a Savings account

One supplier generates a Salary account

One supplier generates a Current account

Pass each supplier to processAccount() method.

Account Number : 1001
Holder Name    : Ravi Kumar
Account Type   : Savings
Balance        : 1200000.0
Active Status  : true
Loan Eligibility : Eligible
Premium Service : Eligible
----------------------------------
Account Number : 1002
Holder Name    : Anita Sharma
Account Type   : Salary
Balance        : 600000.0
Active Status  : true
Loan Eligibility : Not Eligible
Premium Service : Not Eligible
----------------------------------
Account Number : 1003
Holder Name    : Suresh Verma
Account Type   : Current
Balance        : 800000.0
Active Status  : false
Loan Eligibility : Not Eligible
Premium Service : Not Eligible

 */












