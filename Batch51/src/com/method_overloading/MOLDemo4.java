package com.method_overloading;

class Test 
{
	public void accept(double d)
	{
		System.out.println("Double");
	}
	public void accept(float d)
	{
		System.out.println("Float");
	}
}

public class MOLDemo4 
{
	public static void main(String[] args) 
	{
		Test t = new Test();
		t.accept(6);
	}
}

//Here float will be executed because float is the most specific type
