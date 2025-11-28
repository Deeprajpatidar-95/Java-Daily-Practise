package com.method_overloading;

class Test17
{
	public void accept(Number n)
	{
		System.out.println("Number");
	}
	public void accept(Double d)
	{
		System.out.println("Double");
	}
}

public class MOLDemo21 
{
	public static void main(String[] args) 
	{
		Test17 t = new Test17();
		t.accept(12);
	}
}

//Here Number will be executed.