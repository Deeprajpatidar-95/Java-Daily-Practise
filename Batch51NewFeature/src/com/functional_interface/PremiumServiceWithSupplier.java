package com.functional_interface;

import java.util.function.Supplier;

record Customer1(String name, Double balance, Integer age, String accountType)
{
	public String checkPremiumService()
	{
		Supplier<String> isEligible = () ->
		{
			if(balance()>100000 && age()>25 && accountType().equalsIgnoreCase("Savings"))
			{
				return name+" is Eligible for Premium Banking Service...";
			}
			else
			{
				return name+" is Not Eligible for Premium Banking Service...";
			}
		};
		return isEligible.get();
	}
}

public class PremiumServiceWithSupplier 
{
	public static void main(String[] args) 
	{
		String name = IO.readln("Enter your name : ");
		double balance = Double.parseDouble(IO.readln("Enter Balance : "));
		int age = Integer.parseInt(IO.readln("Enter your age : "));
		String accountType = IO.readln("Enter Account type : ");
		
		Customer1 c = new Customer1(name, balance, age, accountType);
		IO.println(c.checkPremiumService());
	}
}

/*
 Develop a scenario-based Java program by using Supplier functional interface to check whether a customer is eligible for Premium Banking Service or not.

🔹 Create one record called Customer

Components :

name : String

balance : Double

age : Integer

accountType : String

🔹 Method Details
Item	Description
Method Name	checkPremiumService()
Parameters	No parameter
Return Type	String
Access Modifier	public
🔹 Business Logic (Using Supplier<String>)

A customer is Eligible for Premium Banking Service if:

a) Account balance should be greater than 100000
b) Age must be greater than or equal to 25
c) Account type must be "Savings"

Use Supplier functional interface to supply the eligibility result.

🔹 ELC Class Requirement

Create an ELC class named PremiumServiceWithSupplier containing the main method.

Use IO class to take input from the user

Create an object of Customer

Call checkPremiumService() method

Display eligibility message

🔹 Test Cases

Test Case 1 :

Enter Customer Name: Amit
Enter Balance: 150000
Enter Age: 28
Enter Account Type: Savings
Amit is Eligible for Premium Banking Service...


Test Case 2 :

Enter Customer Name: Amit
Enter Balance: 80000
Enter Age: 30
Enter Account Type: Savings
Amit is NOT Eligible for Premium Banking Service...


Test Case 3 :

Enter Customer Name: Amit
Enter Balance: 200000
Enter Age: 22
Enter Account Type: Savings
Amit is NOT Eligible for Premium Banking Service...


Test Case 4 :

Enter Customer Name: Amit
Enter Balance: 180000
Enter Age: 35
Enter Account Type: Current
Amit is NOT Eligible for Premium Banking Service...
 */