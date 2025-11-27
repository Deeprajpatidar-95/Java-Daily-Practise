package com.deep.blc;

import java.util.Scanner;

public class Customer 
{
	int customerId;
	String customerName;
	
	
	public void setCustomerData(int cid, String cname)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter customer ID : ");
		cid = Integer.parseInt(sc.nextLine());
		customerId = cid;
		System.out.println("Enter customer name : ");
		cname = sc.nextLine();
		customerName = cname;
		sc.close();
	}
	
	public void getCustomerData()
	{
		System.out.println("Customer id is : "+customerId);
		System.out.println("Customer name is : "+customerName);
	}
}
