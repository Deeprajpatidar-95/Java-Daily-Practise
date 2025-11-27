package com.deep.oop;

import java.util.Scanner;

public class CustomerBank 
{

	public static void main(String[] args) 
	{
		Customer Deep = new Customer();
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter deposite amount :");
		double deposit = Double.parseDouble(sc.nextLine());
	    System.out.println("Current balance is :"+Deep.checkBalance());
	    Deep.deposite(deposit);
	    
		System.out.print("Enter withdraw amount :");
		double withdraw = Double.parseDouble(sc.nextLine());
		System.out.println("Current balance is :"+Deep.checkBalance());
		
		Deep.withdraw(withdraw);
		sc.close();
	}

}
