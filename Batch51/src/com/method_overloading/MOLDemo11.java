package com.method_overloading;

class Test7
{
	public void accept(int d)
	{
		System.out.println("Int");
	}
	public void accept(long s)
	{
		System.out.println("Long");
	}
}

public class MOLDemo11 
{
	public static void main(String[] args) 
	{
		Test7 t = new Test7();
		t.accept(9);
	}
}

//Here int will be executed  because int is the nearest type.
