package com.copy_constructor;

import java.util.Scanner;

public class FixedDepositDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Depositor Name :");
		String name = sc.nextLine();
		
		System.out.print("Enter Deposit Amount :");
		double depositAmount = Double.parseDouble(sc.nextLine());
		
		System.out.print("Enter Duration (in years) :");
		double duration = Double.parseDouble(sc.nextLine());
		
		FixedDeposit f1 = new FixedDeposit(name, depositAmount, duration);
		System.out.println("Original DATA");
		f1.display();
		
		System.out.println();
		System.out.println("Updated Data");
		FixedDeposit f2 = new FixedDeposit(f1);
		f2.display();
		System.out.println("Interest Added : "+f2.calculateInterest());
		System.out.println("Maturity Amount : "+f2.getMaturityAmount());
		sc.close();
		
	}
}

/*
 Class Name: FixedDeposit

Private Fields:

String depositorName

double depositAmount

double durationInYears

double interestRate

double maturityAmount

Constructors:

Parameterized Constructor
→ Initializes all fields.

Copy Constructor
→ Takes another FixedDeposit object as a parameter.
→ Calculates the updated maturity amount after adding the interest to the deposit.
→ Copies other details (like name, rate, and duration) from the original object.

Methods:
public double calculateInterest()

→ Calculates simple interest:
interest = (depositAmount * interestRate * durationInYears) / 100
→ Returns the calculated interest.

public double getMaturityAmount()

→ Returns depositAmount + interest.

public String toString()

→ Returns formatted deposit details.

Interest Rate Logic

If duration ≤ 1 year → rate = 5%

If duration > 1 year and ≤ 3 years → rate = 6.5%

If duration > 3 years → rate = 7.5%

depositorName depositAmount durationInYears

Example Input
Neha 100000 2

Expected Output
--- Original Deposit Details ---
Depositor Name : Neha
Deposit Amount : 100000.0
Duration (in years) : 2.0
Interest Rate : 6.5%

--- Updated Deposit Details (After Interest Calculation using Copy Constructor) ---
Depositor Name : Neha
Deposit Amount : 100000.0
Duration (in years) : 2.0
Interest Rate : 6.5%
Interest Added : 13000.0
Maturity Amount : 113000.0
 */

















