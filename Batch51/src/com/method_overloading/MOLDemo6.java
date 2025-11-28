package com.method_overloading;

class Test2
{
	public void accept(int ...d)
	{
		System.out.println("Int");
	}
	public void accept(char ...d)
	{
		System.out.println("Char");
	}
}

public class MOLDemo6 
{
	public static void main(String[] args) 
	{
		Test2 t = new Test2();
		t.accept();
	}
}

//Here char wil be executed because char is more specific type.
