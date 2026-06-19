package com.equals;

class Product 
{
	private int id;
	private String  name;
	
	public Product(int id, String name) 
	{
		super();
		this.id = id;
		this.name = name;
	}
	
	public int hashCode()
	{
		return this.id;
	}
	
	//@Override
	public boolean equals(Object obj)
	{
		if(obj instanceof Product)
		{
			Product p2 = (Product) obj;
			if(this.id == p2.id && this.name.equals(p2.name))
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

public class EqualsDemo3 
{
	public static void main(String[] args) 
	{
		Product p1 = new Product(111, "Camera");
		Product p2 = new Product(111, "Camera");
		
		IO.println(p1.equals(p2));
		IO.println(p1.hashCode());
		IO.println(p2.hashCode());
		
		IO.println("--------------------------");
		
		Product p3 = new Product(222, "mobile");
		Student s1 = new Student(111, "Deep");
		
		IO.println(p3.equals(s1));
	}
}

class Student
{
	int id;
	String name;
	
	public Student(int id, String name) 
	{
		super();
		this.id = id;
		this.name = name;
	}
}
