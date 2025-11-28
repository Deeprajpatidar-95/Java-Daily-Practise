package com.method_overloading;

class Test15
{
	public void accept(long s)
	{
		System.out.println("Widening");
	}
	public void accept(Integer i)
	{
		System.out.println("Integer");
	}
}

public class MOLDemo19 
{
	public static void main(String[] args) 
	{
		Test15 t = new Test15();
		t.accept(12);
	}
}

//Here widening is having more priority.