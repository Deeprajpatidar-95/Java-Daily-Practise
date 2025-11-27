package com.constructor_chaining;

class Base
{
	public Base()
	{
		this(15);
		System.out.println("No argument constructor of Base Class :");
	}
	
	public Base(int x)
	{
		System.out.println("Parameterized constructor of Base Class :"+x);
	}
}

class Derived extends Base
{
	public Derived()
	{
		super();
		System.out.println("No argument Constructor derived class :");
	}
}

public class ConstructorChainingDemo5 
{
	public static void main(String[] args) 
	{
		//Derived d = new Derived();
	}
}
