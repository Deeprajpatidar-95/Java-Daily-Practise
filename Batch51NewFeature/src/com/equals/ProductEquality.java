package com.equals;


class Product1
{
	private int productId;
	private String productName;
	
	public Product1(int productId, String productName) 
	{
		super();
		this.productId = productId;
		this.productName = productName;
	}
	
	@Override
	public int hashCode() 
	{
		return this.productId;
	}
	
	@Override
	public boolean equals(Object obj)
	{
		if(obj instanceof Product1)
		{
			Product1 p2 = (Product1) obj;
			if(this.productId==p2.productId && this.productName.equals(p2.productName))
			{
				return true;
			}
			else
			{
				return false;
			}
		}
		else
		{
			IO.println("Object are not comparable Object...");
			return false;
		}
	}	
}

public class ProductEquality 
{
	public static void main(String[] args) 
	{
		Product1 p1 = new Product1(101, "Laptop");
		Product1 p2 = new Product1(101, "Laptop");
		
		IO.println(p1==p2);
		
		IO.println(p1.equals(p2));
		IO.println(p1.hashCode()+" : "+ p2.hashCode());
		
		IO.println("............................................");
		
		Product1 p3 = new Product1(102, "Mobile");
		Employee e = new Employee(102, "Deepraj");
		
		IO.println(p3.equals(e));
		IO.println(p3.hashCode());
		IO.println(e.hashCode());
	}
}

class Employee
{
	private int id;
	private String name;
	
	public Employee(int id, String name) 
	{
		super();
		this.id = id;
		this.name = name;
	}
}

/*
 * ------------
Create an application to compare two objects based on the content by overriding the equals(Object obj) method of Object class.

Create a BLC class called Product

Instance variables :
private int productId
private String productName

Create a parameterized constructor to initialize all properties.

Override equals(Object obj) method from Object class to compare the content of Product object, Make sure that if end user try to compare the content of two different objects (Product and Employee) then program should provide proper message.

Create an ELC class ProductEquality to test your application by creating two objects of Product class to compare the content by calling Product class overridden equals(Object obj) method.

Follow the equals() and hashCode() contract.
 */




















