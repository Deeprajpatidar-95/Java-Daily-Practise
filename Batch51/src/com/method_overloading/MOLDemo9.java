package com.method_overloading;

class Test5
{
	public void accept(double ...d)
	{
		System.out.println("Double");
	}
	public void accept(long ...d)
	{
		System.out.println("long");
	}
}

public class MOLDemo9 
{
	public static void main(String[] args) 
	{
		Test5 t = new Test5();
		t.accept();
	}
}

//Here long will be executed because long is the most specific type.
