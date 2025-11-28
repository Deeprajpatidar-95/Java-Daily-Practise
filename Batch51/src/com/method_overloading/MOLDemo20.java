package com.method_overloading;

class Test16
{
	public void accept(int ...s)
	{
		System.out.println("Var args");
	}
	public void accept(Integer i)
	{
		System.out.println("Autoboxing");
	}
}

public class MOLDemo20 
{
	public static void main(String[] args) 
	{
		Test16 t = new Test16();
		t.accept(12);
	}
}

//Here autoboxing will be executed.