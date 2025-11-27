package com.shallow_copy;

import java.util.Scanner;

public class BankDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Account Number : ");
		int accNum = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Account Holder Name : ");
		String holderName = sc.nextLine();
		
		System.out.print("Enter Initial Balance  : ");
		double balance = Double.parseDouble(sc.nextLine());
		
		Bank b1 = new Bank(accNum, holderName, balance);
		System.out.println("Account Type : "+b1.getAccountType());
		b1.displayData();
		
		
		System.out.println();
		System.out.print("Enter Account Number : ");
		int accNumber = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Account Holder Name : ");
		String holdName = sc.nextLine();
		
		System.out.print("Enter Initial Balance  : ");
		double balanc = Double.parseDouble(sc.nextLine());
		
		Bank b2 = b1;
		b2.setAccNum(accNumber);
		b2.setHolderName(holdName);
		b2.setBalance(balanc);
		
		System.out.println("Enter amount to deposit");
		double amount =Double.parseDouble(sc.nextLine());
		b2.deposite(amount);
		System.out.println("Enter amount to withdraw");
		double wamount = Double.parseDouble(sc.nextLine());
		b2.withdraw(wamount);
		System.out.println();
		System.out.println("After modification :");
		
		b1.displayData();
		System.out.println("Account Type : "+b1.getAccountType());
//		System.out.println();
//		b2.displayData();
//		System.out.println("Account Type : "+b2.getAccountType());
		
		sc.close();
	}
}

/*
Enter Account Number : 1001
Enter Account Holder Name : Alice
Enter Initial Balance : 75000

Original Account Details :
Account Number : 1001
Account Holder : Alice
Balance        : 75000.0

Enter Deposit Amount : 30000
Enter Withdraw Amount : 20000

Updated Account Details (Cloned Account) :
Account Number : 1001
Account Holder : Alice
Balance        : 85000.0

Account Type : Regular Account
 */

















