package com.elc;

import java.util.Scanner;

import com.blc.Loan;

public class LoanDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter loan amount :");
		double amount = Double.parseDouble(sc.nextLine());
		
		System.out.print("Enter Interest Rate :");
		double interestRate = Double.parseDouble(sc.nextLine());
		
		System.out.print("Enter Number of months for loan :");
		int durationMonths = Integer.parseInt(sc.nextLine());
		
		Loan l1 = new Loan(amount, interestRate, durationMonths);
		
		l1.displayData();
		sc.close();
	}
}


/*
 * Create a class Loan (Business Logic Class)
Instance Variables:(private for all the fields)
Name     	 Type
---------	 -------
 principal      : double
 interestRate 	: double
 durationMonths	: int
 
 Create a parameterized constructor to initialilize all the fields.If any of the given input (through Parameter Variables) is 0 OR -ve print an error message "Error" and terminate the program

 Generate getter for all the fields.

 Create Another ELC class CheckLoanDeatils with main method. 
 By using Scanner class pass the value to parameter variables to initialize the non static field.

 In ELC class, Print complete detials of Loan as shown in the Test cases.

 Test Case for Output :
 -----------------------
Enter Loan Amount :15000
Enter Interest Rate :8.2
Enter number of months for Loan :120
Principal: 15000.0
Interest Rate (Yearly %): 8.2
Duration (months): 120
*/
