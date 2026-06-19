package com.equals;

class Customer1
{
	private int id;
	private String name;
	
	public Customer1(int id, String name) 
	{
		super();
		this.id = id;
		this.name = name;
	}
	
//	@Override
	public int hashCode()
	{
		return this.id;
	}
	
	@Override
	public boolean equals(Object obj)
	{
		int id1 = this.id;
		String name1 = this.name; 
		
		Customer1 c2 = (Customer1) obj;
		
		int id2 = c2.id;
		String name2 = c2.name;
		
		if(id1==id2 && name1.equals(name2))
		{
			return true;
		}
		else
		{
			return false;
		}
	}
}

public class EqualsDemo2 
{
	public static void main(String[] args) 
	{
		Customer1 c1 = new Customer1(111,"Scott");
		Customer1 c2 = new Customer1(111,"Scott");
		
		IO.println(c1==c2);
		IO.println(c1.equals(c2));
		IO.println(c1.hashCode());
		IO.println(c2.hashCode());
	}
}
