package com.this_keyword;

import java.util.Scanner;

public class CustmerDemo 
{
	public static void main(String[] args) 
	{
		Customer c1 = new Customer();
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter customer ID :");
		int id = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter customer name :");
		String name = sc.nextLine();
		
		System.out.print("Enter customer salary :");
		double salary = Double.parseDouble(sc.nextLine());
		
		c1.setCustmerData(id, name, salary);
		c1.getCustmerData();
		sc.close();
	}
}
