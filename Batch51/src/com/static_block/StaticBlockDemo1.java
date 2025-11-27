package com.static_block;

class Foo
{
	Foo()
	{
		super();
		System.out.println("Non argument constructor");
	}
	{
		System.out.println("Non static block");
	}
	
	static 
	{
		System.out.println("Static block");
	}	
}

public class StaticBlockDemo1 
{
	public static void main(String[] args) 
	{
		System.out.println("Main Method execute");
	}

}
