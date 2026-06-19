package com.scenario_based_mol;

import java.util.Scanner;

class Payment
{
	public void makePayment(double amount)
	{
		if(validateAmount(amount))
		{
			System.out.println("Processing payment via Cash..");
			System.out.println("Amount Paid RS :"+amount);
			System.out.println("Payment Successful!");
		}
		else
		{
			System.err.println("Invalid");
			System.exit(0);
		}
	}
	public void makePayment(String cardHolderName, String creditCard, double amount)
	{	
		if(validCardNumber(creditCard))
		{
			System.out.println("Processing payment via CreditCard...");
			System.out.println("Card Holder Name :"+cardHolderName);
			System.out.println("Credit card Number :"+maskCardNumber(creditCard));
			System.out.println("Amount Paid RS :"+amount);
		}
		else
		{
			System.err.println("Invalid");
			System.exit(0);
		}
		
	}
	public void makePayment(String debitCard, double amount)
	{
		if(validCardNumber(debitCard))
		{
			System.out.println("Processing payment via DebitCard...");
			System.out.println("Debit card Number :"+maskCardNumber(debitCard));
			System.out.println("Amount Paid RS :"+amount);
		}
		else
		{
			System.err.println("Invalid");
			System.exit(0);
		}
	}
	
	private boolean validateAmount(double amount)
	{
		if(amount<=0)
		{
			return false;
		}
		else
		{
			return true;
		}
	}
	
	private boolean validCardNumber(String cardNumber)
	{
		if(cardNumber.length()==16)
		{
			return true;
		}
		else
		{
			return false;
		}
	}
	
	private String maskCardNumber(String cardNumber)
	{
		return "****_****_****_"+cardNumber.substring(12);
	}
}

public class PaymentProcessing 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Payment Menu");
		System.out.println("Please select any one Payment Method from the Menu :");
		System.out.println("\t\t 1) Payment by using Cash ");
		System.out.println("\t\t 2) Payment by using Credit Card ");
		System.out.println("\t\t 3) Payment by using Debit Card ");
		
		Payment p = new Payment();
		while(true)
		{
			System.out.print("Enter choice :");
			int choice = Integer.parseInt(sc.nextLine());
		switch(choice)
		{
		case 1:
		{
			System.out.print("Enter Amount :");
			double amount = Double.parseDouble(sc.nextLine());
			p.makePayment(amount);
			break;
		}
		case 2:
		{
			System.out.print("Enter Card Holder Name :");
			String name = sc.nextLine();
			System.out.print("Enter Credit Card Number :");
			String cardNumber = sc.nextLine();
			System.out.print("Enter Amount :");
			double amount = Double.parseDouble(sc.nextLine());
			p.makePayment(name, cardNumber, amount);
			break;
		}
		case 3: 
		{
			System.out.print("Enter Debit Card Number :");
			String cardNumber = sc.nextLine();
			System.out.print("Enter Amount :");
			double amount = Double.parseDouble(sc.nextLine());
			p.makePayment(cardNumber, amount);
			break;
		}
		case 4:
		{
			System.out.println("Thank for visiting this payment menu :");
			sc.close();
			return;
		}
		default : System.out.println("Invalid Choice");
		}
		}
	}
}



/*
	Overloading
Easy
100 points
• 130 min suggested
Problem Description
Develop a scenario based program by using Method Overloading for processing the payment
using different available options like Cash Payment, Credit Card and Debit Card Payment.

Create one BLC class called Payment.

Write 3 overloaded methods makePayment()

1) Method Name     : makePayment()
Argument           : 1 argument of type double amount
Return Type        : void
Access modifier    : public
In this method validate the parameter variable by using one Helper method (private
method) validateAmount() to take only positive amount [Description is given below]

2) Method Name     : makePayment()
Argument           : 3 arguments [String cardHolderName, String creditCardNumber,double amount]
Return Type        : void
Access modifier    : public
In this method validate the parameter variable amount and creditCardNumber through
Helper methods, amount must be positive integer and creditCardNumber must be of
16 digits exactly.

3) Method Name     : makePayment()
Argument           : 2 arguments [String debitCardNumber, double amount]
Return Type        : void
Access modifier    : public
In this method validate the parameter variable amount and debitCardNumber though
Helper methods, amount must be positive integer and debitCardNumber must be of
16 digits exactly.

HELPER METHODS (Must be private so accessible from inside Payment class only)
[For more about helper method, read the notes, Access modifier topic, public access modifier]

1) Method Name    : validateAmount()
Argument          : 1 argument double amount
Return Type       : boolean
Access modifier   : private
In this method validate the amount, if amount is 0 or less than 0, print an error
message and return false otherwise return true.

2) Method Name  : validateCardNumber()
Argument        : 1 argument String cardNumber.
Return Type     : boolean
Access modifier : private
In this method validate the card number for its length, if length is exactly 16 digits
then return true otherwise return false.

3) Method Name  : maskCardNumber()
Argument        : 1 argument String cardNumber.
Return Type     : String
Access modifier : private
By using this method we should display only last 4 digit of card (Credit OR Debit both)
only.[See the Test cases for more details in the below of this question]

Create an ELC class called PaymentProcess.

Inside main method display the following details as a Menu.
System.out.println("Payment Menu");
System.out.println("Please select any one Payment Method from the Menu :");
System.out.println("\t\t 1) Payment by using Cash ");
System.out.println("\t\t 2) Payment by using Credit Card ");
System.out.println("\t\t 3) Payment by using Debit Card ");

Write Switch case with Scanner class to make the payment through different Options :

Sample Input Format
For Cash Payment
Choice: 1
Amount: <positive amount>

For Credit Card Payment

Choice: 2
Card Holder Name: <name>
Credit Card Number: <16-digit number>
Amount: <positive amount>

For Debit Card Payment
Choice: 3
Debit Card Number: <16-digit number>
Amount: <positive amount>

Processing payment via Credit Card...
Card Holder: <name>
Card Number: *-*-**-<last 4 digits>
Amount Paid RS :<amount>
Payment Successful!

Examples
Example 1
Input:
1
1200
Output:
Processing payment via Cash...
Amount Paid RS :12000.0
Payment Successful!
Explanation:
Payment Menu Please select any one Payment Method from the Menu : 1) Payment by using Cash 
2) Payment by using Credit Card 3) Payment by using Debit Card Please enter your Payment choice [1/2/3] 
1 Enter the amount you want to pay through cash : 12000 Processing payment via Cash... Amount Paid RS :12000.0 Payment Successful!
 */




























