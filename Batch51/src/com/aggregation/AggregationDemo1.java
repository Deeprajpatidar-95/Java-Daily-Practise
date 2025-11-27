package com.aggregation;

import java.util.Scanner;

public class AggregationDemo1 
{
	public static void main(String[] args) 
	{
	    Scanner sc = new Scanner(System.in);	      
	    System.out.print("Enter Customer ID :");
	    int id = Integer.parseInt(sc.nextLine());
	    
	    System.out.print("Enter Customer Name :");
	    String name = sc.nextLine();
	    
	    System.out.print("Enter Customer Phone :");
	    String phone = sc.nextLine();
	    
	    Customer c = new Customer(id, name, phone);
	    
	    System.out.print("Enter Order ID :");
	    int id1 = Integer.parseInt(sc.nextLine());
	    
	    System.out.print("Enter Order Name :");
	    String name1 = sc.nextLine();
	    
	    System.out.print("Enter Order Amount :");
	    double amount = Double.parseDouble(sc.nextLine());
	    
	    Order o = new Order(id1, name1, amount, c);
	    o.display();
	    sc.close();
	    
	}
}
