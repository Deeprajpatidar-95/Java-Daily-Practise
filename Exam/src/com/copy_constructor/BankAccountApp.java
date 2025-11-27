package com.copy_constructor;

import java.util.Scanner;

public class BankAccountApp 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Holder Name :");
		String name = sc.nextLine();
		
		System.out.print("Enter Principal Amount :");
		double principalAmount = Double.parseDouble(sc.nextLine());
		
		System.out.print("Enter Time (in months) :");
		double timeInMonths = Double.parseDouble(sc.nextLine());
		
		BankAccount b1 = new BankAccount(name, principalAmount, timeInMonths);
		System.out.println();
		System.out.println("--- Original Account Details ---");
		b1.display();
		
		System.out.println();
		System.out.println("--- Updated Account Details (After Interest Calculation using Copy Constructor) ---");
		BankAccount b2 = new BankAccount(b1);
		b2.display();
		System.out.println("Interest Added : "+b2.calculateInterest());
		System.out.println("Final Amount : "+b2.getFinalAmount());
		sc.close();
	}
}

/*
 class BankAccount

(all field private)

String accountHolderName
double principalAmount
double timeInMonths;
double interestRate
double finalAmount

Constructors:

Parameterized Constructor
→ Initializes all the above fields.

Copy Constructor
→ Takes another BankAccount object as an argument.
→ Calculates the updated final amount after adding interest to the principal.
→ Copies all other data (like name, rate, time, etc.) from the original object.

Methods:
public double calculateInterest()

→ Calculates simple interest based on time and rate:

interest = (principalAmount * interestRate * timeInMonths) / 100


Returns the calculated interest.

public double getFinalAmount()

→ Returns the principal + interest.

public String toString()

→ Returns formatted account details.

 Interest Rate Logic

If time ≤ 1 month → rate = 20%

If time > 1 and ≤ 1.5 months → rate = 22%

If time > 1.5 months → rate = 25%

Input Format
accountHolderName principalAmount timeInMonths

Output Format
--- Original Account Details ---
<Original Object Details>

--- Updated Account Details (After Interest Calculation using Copy Constructor) ---
<New Object Details>

Interest Added : <calculated interest>
Final Amount : <new finalAmount>

Amit 20000 1.5
Output:
--- Original Account Details ---
Account Holder : Amit
Principal Amount : 20000.0
Time (in months) : 1.5
Interest Rate : 22.0%

--- Updated Account Details (After Interest Calculation using Copy Constructor) ---
Account Holder : Amit
Principal Amount : 20000.0
Time (in months) : 1.5
Interest Rate : 22.0%
Interest Added : 6600.0
Final Amount : 26600.0
 */


















