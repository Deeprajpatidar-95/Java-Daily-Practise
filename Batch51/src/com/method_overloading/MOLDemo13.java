package com.method_overloading;

class Test9
{
	public void accept(Object x)
	{
		System.out.println("Object");
	}
	public void accept(String s)
	{
		System.out.println("String");
	}
}

public class MOLDemo13 
{
	public static void main(String[] args) 
	{
		Test9 t = new Test9();
		t.accept("NIT");
	}
}

//Here String will be executed.
