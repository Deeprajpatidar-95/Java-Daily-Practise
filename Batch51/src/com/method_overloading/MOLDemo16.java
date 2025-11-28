package com.method_overloading;

class Test12
{
	public void accept(Number s)
	{
		System.out.println("Number");
	}
	public void accept(Integer i)
	{
		System.out.println("Integer");
	}
}

public class MOLDemo16 
{
	public static void main(String[] args) 
	{
		Test12 t =new Test12();
		t.accept(12);
	}
}

//Here Integer will be executed.

