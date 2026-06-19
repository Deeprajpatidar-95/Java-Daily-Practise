package com.abstract_demo;

import java.util.Scanner;

abstract class Cake
{
	private String shape;
	private String flavor;
	private int quantity;
	public static double price = 400;
	
	
	public Cake(String shape, String flavor, int quantity)
	{
		super();
		this.shape = shape;
		this.flavor = flavor;
		this.quantity = quantity;
	}


	public String getShape() 
	{
		return shape;
	}


	public void setShape(String shape) 
	{
		this.shape = shape;
	}


	public String getFlavor() 
	{
		return flavor;
	}


	public void setFlavor(String flavor) 
	{
		this.flavor = flavor;
	}


	public int getQuantity()
	{
		return quantity;
	}


	public void setQuantity(int quantity) 
	{
		this.quantity = quantity;
	}


	public static double getPrice() 
	{
		return price;
	}


	public static void setPrice(double price) 
	{
		Cake.price = price;
	}
	
	public String toString()
	{
		double total = getQuantity() * getPrice();
		return "A"+getShape()+" "+getFlavor()+" Of "+getQuantity()+"KG is Ready @ Rs."+total+"";
	}
	
}

class OrderedCake extends Cake
{
	private String message;
	
	public OrderedCake()
	{
		super("Round","Vanila", 1);
	}
	
	public OrderedCake(String shape, String flavor, int quantity)
	{
		super(shape, flavor, quantity);
	}
	public OrderedCake(String shape, String flavor, int quantity, String message)
	{
		super(shape, flavor, quantity);
		this.message = message;
	}
	
	public String toString()
	{
		double total = getQuantity()*getPrice();
		if(message!=null && !message.isEmpty())
		{
			return "A"+getShape()+" "+getFlavor()+" Cake Of "+getQuantity()+"KG is Ready with "+message+" @ RS."+total+"";
		}
		else
		{
			return super.toString();
		}
	}
	
}

public class CakeOrder 
{ 
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		String shape = IO.readln("Enter shape of cake ");
		String flavor = IO.readln("Enter flavor of cake ");
		int qunt = Integer.parseInt(IO.readln("Enter quantity of cake "));
		String message = IO.readln("Enter some message ");
		
		OrderedCake order;
		if(shape.isBlank() && flavor.isBlank() && qunt<=0)
		{
			order = new OrderedCake();
			IO.println(order);
		}

		else if(message.trim().isEmpty())
		{
			order = new OrderedCake(shape, flavor, qunt);
		    System.out.println(order);
		}
		else
		{
		    order = new OrderedCake(shape, flavor, qunt, message);
		    System.out.println(order);
		}
		sc.close();
	}
}

/*
 * Assignment 01:
--------------
Create a program on abstract class to display Cake details with message and without
event message.

Coding Requirements :
--------------------
Create a BLC class called Cake with following attributes :

Attributes/Properties/Fields: [Access modifier is private for all the fields]

Attribute Name : shape String
Attribute Name :flavor String
Attribute Name :quantity int
public static double price = 400;

Create a Parameterized Constructor to initialize only shape, flavor and quantity.
[Don't initialize price through Constructor, Manual Initialization]

Methods :
  1) Define setters and getters for all non static fields
  2) Name of the method : toString()
     Return Type : String
     Modifier : public.
     Task : It must return the data as per below format/example.
     "A Round Chocolate Cake Of 4 KG is Ready @ Rs.1600.0"
     
Create an inherited class "OrderedCake". Inherit this from "Cake"
Define the following Attributes
Attributes: [private for all the fields]
Attribute name : message String

Constructors:(3 only)
   1) No argument Constructor : Ensure shape is Round, flavour is Vanilla,
      qty is 1 kg and price is 400. [see the output test cases]
   2) Parameterized public Constructor : For shape,flavor,quantity
   3) Parameterized public Constructor : For shape,flavor,quantity and message.
   Price is to be dynamically changed @400 per Kg.
Methods :
Name of the method : toString()
     Return Type : String
     Modifier : public.
     Task :Print the following if message is not null 
    "A Square Pineapple Cake of 3KG is Ready with Happy Birthday message @ Rs.1200.0".
      Otherwise display the message from superclass.
      
      
Create an ELC class CakeOrder to display cake details with price and message.

Test Cases for Output :
------------------------
A Round Vanila Cake Of 1 KG is Ready @ Rs.400.0
A Round Chocolate Cake Of 4 KG is Ready @ Rs.1600.0
A Square Pineapple Cake Of 3KG is Ready with Happy Birthday message @ Rs.1200.0
 */












