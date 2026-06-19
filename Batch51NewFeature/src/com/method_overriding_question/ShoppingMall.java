package com.method_overriding_question;

import java.util.Scanner;

class Customer
{
	protected String name;
	protected double totalAmount;
	
	Customer(String name)
	{
		if(name==null || name.isBlank())
		{
			IO.println("Name cannot be empty...");
			System.exit(0);
		}
		this.name = name;
	}
	
	public double calculateBill(double ...prices)
	{
		
		for(double price : prices)
		{
			if(price<0)
			{
				System.err.println("Amount cannot be negative..");
				System.exit(0);
			}
		totalAmount = totalAmount+price;
		}
		return totalAmount;
	}
	
	public void printDetails()
	{
		System.out.println("Welcome to Hyderabad Mall : ");
		System.out.println("Customer name : "+this.name);
		
	}
}

class GeneralCustomer extends Customer
{
	GeneralCustomer(String name)
	{
		super(name);
	}
	
	@Override
	public double calculateBill(double ...prices)
	{
		totalAmount = super.calculateBill(prices);
		super.printDetails();
		System.out.println("Total cost RS :"+this.totalAmount);
		System.out.println("Discount : no discount for general customers.");
		return totalAmount;
	}
	
}

class PrimeCustomer extends Customer
{
	protected double discountRate = 10.0;
	public PrimeCustomer(String name) 
	{
		super(name);
	}
	
	public double calculateBill(double ...prices)
	{
		totalAmount = super.calculateBill(prices);
		double discount = (totalAmount*discountRate)/100;
		super.printDetails();
		System.out.println("Total cost RS :"+this.totalAmount);
		System.out.println("Discount RS :"+discount);
		System.out.println("Final Amount RS :"+(totalAmount-discount));
		return totalAmount;
	}
}

class VIPCustomer extends Customer
{
	protected double discountRate = 15.0;
	
	public VIPCustomer(String name)
	{
		super(name);
	}
	
	public double calculateBill(double ...prices)
	{
		totalAmount = totalAmount+super.calculateBill(prices);
		double discount = (totalAmount*discountRate)/100;
		super.printDetails();
		System.out.println("Total cost RS :"+this.totalAmount);
		System.out.println("Discount RS :"+discount);
		System.out.println("Final Amount RS :"+(totalAmount-discount));
		return totalAmount;
	}
}

public class ShoppingMall 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		IO.println(" Please select the Customer Type to get additional Discount :");
		IO.println("\t\t\t 1) General Customer");
		IO.println("\t\t\t 2) Prime Customer");
		IO.println("\t\t\t 3) VPI Customer");
		
		Customer customer = null;
		int choice  = Integer.parseInt(IO.readln("Please Enter your choice :"));
		String name = IO.readln("Please Enter your Name :");
		int noOfItem = Integer.parseInt(IO.readln("Enter number of Items :"));
		IO.println("Please Enter the Item Name and Price :");
		
		double itemPrice1[] = new double[noOfItem];
		for(int i=0; i<noOfItem; i++)
		{
			IO.print(i+1+") Item name :");
			String itemname = IO.readln();
			IO.print(i+1+") Item Price :");
			double itemprice = Double.parseDouble(IO.readln());
			itemPrice1[i] = itemprice;
		}
		switch(choice)
		{
		case 1 ->
		{
			customer = new GeneralCustomer(name);
			generateBill(customer, itemPrice1);
		}
		case 2 ->
		{
			customer = new PrimeCustomer(name);
			generateBill(customer, itemPrice1);
			customer.printDetails();
		}
		case 3 ->
		{
			customer = new VIPCustomer(name);
			generateBill(customer, itemPrice1);
		}
		}
	}
	
	public static void generateBill(Customer cust, double ...prices)
	{
		System.out.println();
		cust.calculateBill(prices);
	}
}



/*
 * Skip to main content
Google Classroom
Classroom
Batch 51 (A)
Java Batch 51 ( 10th Sep 2025 )
Method Overriding Scenario
Assignment details
Method Overriding Scenario
Ravi Shankar
•
9:01 AM
100 points
Batch_51_Assignment.txt
Text

Class comments
Your work
Assigned
Private comments
   Create a Shopping Mall Application project by using Method Overriding Concept to display
   and accept different kinds of discount given to their customers like PrimeCustomer and 
   VIPCustomer (No discount for General Customer)
   
   Summary :
   
   [Super class : Customer
   Subclasses (GeneralCustomer, PrimeCustomer, VIPCustomer) 
   override the calculateBill method to implement different discount rules as well as override printDetails() method for printing the data]
   
   Coding Requirements :
   -----------------------
   Create a BLC class Customer
   Fields : 
   name String Protected
   total double protected

   Use a parameterized constructor to initialize  the fields, In this constructor provide
   error message, if name is null or empty (see test cases for more details)

    Methods :
    
    1) Method Name 		: calculateBill()
       Parameter   		: One Parameter of type double var args [double... prices]
       Return Type 		: double
       Access modifier		: public

       In this method using var args receive item price, Give an error message and exit, if Item price is negative, Calculate the total bill by adding all the item price
       received through var args.

    2) Method Name 		: printDetails()
       Parameter   		: No parameter
       Return Type 		: void
       Access modifier		: public
       In this method print customer name, total cost and no discount for general 
       customer.     
      

   Create another BLC class GeneralCustomer which is the sub class of Customer

   Fields : No fields 

   Take a parameterized constructor to initialize super class properties.
 
    Method :
     
    1) Method Name 		: calculateBill()
       Parameter   		: One Parameter of type double var args [double... prices]
       Return Type 		: double
       Access modifier		: public       
       In this overridden method, call the super class calculateBill() method to calculate the price and return the total amount.
       
    Create another BLC class PrimeCustomer which is the sub class of Customer

    Fields : 
    protected double discountRate = 10.0; 
    
    Take a parameterized constructor to initialize super class properties.

     1) Method Name 		: calculateBill()
       Parameter   		: One Parameter of type double var args [double... prices]
       Return Type 		: double
       Access modifier		: public       
       In this overridden method, call the super class calculateBill() method to calculate the price and return the total amount.

      2) Method Name 		: printDetails()
       Parameter   		: No parameter
       Return Type 		: void
       Access modifier		: public
       In this method give 10% discount on total bill, calculate final bill after subtracting the the discount amount from the final bill. Print name, total amount, discount amount and final amount.[See the Test cases]

    
    Create another BLC class VIPCustomer which is the sub class of Customer

    Fields : 
    protected double discountRate = 15.0; 
    
    Take a parameterized constructor to initialize super class properties.

    1) Method Name 		: calculateBill()
       Parameter   		: One Parameter of type double var args [double... prices]
       Return Type 		: double
       Access modifier		: public       
       In this overridden method, call the super class calculateBill() method to calculate the price and return the total amount.

      2) Method Name 		: printDetails()
       Parameter   		: No parameter
       Return Type 		: void
       Access modifier		: public
       In this method give 15% discount on total bill, calculate final bill after subtracting the the discount amount from the final bill. Print name, total amount, discount amount and final amount.[See the Test cases]


    Create an ELC class ShoppingMall with main method to test this application. 
    
    Method :
     1) Method Name 	: generateBill()
       Argument   	: Two arguments [Customer cust, double... prices]
       Return Type 	: void
       Access modifier	: public and static 
       
       This method will receive Customer object and item price using var args and call
       appropriate object overridden method of sub classes to generate the bill.
       
       For Item price, Take an array variable to store multiple item prices.       
    
    Write Switch case with Scanner class in the main method
    to Test the application as shown in the below Test Cases.

    Test Cases for Output :
    ------------------------
    Test Case 1 :
    -------------
    Please select the Customer Type to get additional Discount :
		 1) General Customer 
		 2) Prime Customer 
		 3) VIP Customer 
		 
		System.out.println("Please enter Customer type :");
		1
		Please Enter your Name :
		Mr Ravishankar
		Enter number of Items :
		2
		Please Enter the Item Name and Price :
		1)Item Name :T-Shirt
		  Item Price :2300
		2)Item Name :Jeans
		  Item Price :4500
		Welcome to Hyderabad Mall  :
		Customer: Mr Ravishankar
		Total cost RS : 6800.0
		Discount: No discount for general customers.

    Test Case 2 :
    -------------
    Please select the Customer Type to get additional Discount :
		 1) General Customer 
		 2) Prime Customer 
		 3) VIP Customer 
		
		System.out.println("Please enter Customer type :");
		2
		Please Enter your Name :
		Mr Scott
		Enter number of Items :
		3
		Please Enter the Item Name and Price :
		1)Item Name :Mobile
		  Item Price :12890
		2)Item Name :Laptop
		  Item Price :86000
		3)Item Name :Watch
		  Item Price :2300
		Welcome to Hyderabad Mall :
		Customer: Mr Scott
		Total cost RS :101190.0
		Discount RS :10119.0
		Final amount RS :91071.0

    Test Case 3 :
    -------------
    Please select the Customer Type to get additional Discount :
		 1) General Customer 
		 2) Prime Customer 
		 3) VIP Customer 
		Please enter Customer type :
		3
		Please Enter your Name :
		Mr Alen
		Enter number of Items :
		3
		Please Enter the Item Name and Price :
		1)Item Name :Washing Machine
		  Item Price :34000
		2)Item Name :Smart TV
		  Item Price :90000
		3)Item Name :Laptop
		  Item Price :95000
		Welcome to Hyderabad Mall :
		Customer: Mr Alen
		Total cost RS :219000.0
		Discount RS :32850.0
		Final amount RS :186150.0



    Test Cases for Input Validation :
    ---------------------------------
    Test Case 1:
    -------------
    Please select the Customer Type to get additional Discount :
		 1) General Customer 
		 2) Prime Customer 
		 3) VIP Customer 
	Please enter Customer type :
	1
	Please Enter your Name :
	
	Customer name cannot be empty.

    Test Case 2:
    -------------
    Please select the Customer Type to get additional Discount :
		 1) General Customer 
		 2) Prime Customer 
		 3) VIP Customer 
	Please enter Customer type :
	2
	Please Enter your Name :
	Mr Scott
	Enter number of Items :
	1
	Please Enter the Item Name and Price :
	1)Item Name :Laptop
	  Item Price :-90000
	Welcome to Hyderabad Mall :
	Item price cannot be negative.
Batch_51_Assignment.txt
Displaying Batch_51_Assignment.txt.
 */












