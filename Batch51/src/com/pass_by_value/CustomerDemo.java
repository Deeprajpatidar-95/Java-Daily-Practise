package com.pass_by_value;

import java.util.Scanner;

public class CustomerDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter customer bill :");
		double bill = Double.parseDouble(sc.nextLine());
		
		Customer cust = new Customer(bill);
		System.out.println("First Time :"+cust.getBill());
		
		accept(cust);
		System.out.println("Second time :"+cust.getBill());
		sc.close();
	}
	
	public static void accept(Customer c1)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter new bill :");
		double bi = Double.parseDouble(sc.nextLine());
		c1.setBill(bi);
		sc.close();
	}
}
