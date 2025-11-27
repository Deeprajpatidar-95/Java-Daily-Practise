package com.elc;

import java.util.Scanner;

import com.blc.Bank;

public class BankDemo 
{
	public static void main(String[] args) 
	{
		Bank SBI = new Bank();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("===========Welcome to SBI Bank============");
		System.out.print("Enter customer Name :");
		String name = sc.nextLine();
		
		System.out.print("Enter account Number :");
		int accNumber = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Opening Balance :");
		double balance = Double.parseDouble(sc.nextLine());
		
		System.out.println("Custome account created successfully ! ");
		
		SBI.setCustomerDetails(accNumber, name, balance);
		while(true) {
		
		
			    System.out.println("=========MENU=========");
			    
			     System.out.println("1. Deposit");
			     System.out.println("2. Withdraw");
			     System.out.println("3. Chech balance");
			     System.out.println("4. Display Customer Details");
			     System.out.println("5. Exit");
			     System.out.print("Enter your choice :");
					int choice = Integer.parseInt(sc.nextLine());
					
		           switch(choice)
		           {
		           case 1 -> {
		        	   System.out.print("Enter Deposit amount :");
		        	   double amount = Double.parseDouble(sc.nextLine());
		        	   SBI.deposit(amount);
		           }
		           case 2 -> 
		           {
		        	   System.out.print("Enter Withdraw amount :"); 
		        	   double amount = Double.parseDouble(sc.nextLine());
		        	   SBI.withdraw(amount);
		           }
		           case 3 ->
		           {
		        	   System.out.println("Current Balance :"+SBI.getCurrentBalance());
		           }
		           case 4 -> 
		           {
		        	   System.out.println("Customer : "+SBI);
		           }
		           case 5 -> 
		           {
		        	   System.out.println("Thank you for banking with SBI Bank!!!");
		        	   sc.close();
		        	  System.exit(0);
		           }
		           default -> {
		        	   System.out.println("Invalid choice");
		           }
		       }
		           
		         
		}	
}
}
