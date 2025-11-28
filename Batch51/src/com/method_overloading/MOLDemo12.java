package com.method_overloading;

class Test8
{
	public void accept(Object s)
	{
		System.out.println("Object");
	}
	
	public void accept(String s)
	{
		System.out.println("String");
	}
}

public class MOLDemo12 
{
	public static void main(String[] args) 
	{
		Test8 t = new Test8();
		t.accept(9);
	}
}
//Here Object will be executed.