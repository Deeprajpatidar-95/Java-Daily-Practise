package com.deep.elc;

import java.util.Scanner;

import com.deep.blc.Discount;

public class ShoppingCart 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter customer name : ");
		String name = sc.nextLine();
		System.out.print("Enter bill amount : ");
		double billAmount = Double.parseDouble(sc.nextLine());
		System.out.println("---------BILL SUMMARY----------");
		System.out.println("Customer name : "+name);
		System.out.println("Original bill : "+billAmount);
		System.out.println("Amount payable after discount :"+Discount.calculateDiscount(billAmount));
		sc.close();
	}

}
