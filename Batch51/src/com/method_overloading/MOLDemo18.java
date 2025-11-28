package com.method_overloading;

class Test14
{
	public void accept(Number s)
	{
		System.out.println("Number");
	}
	public void accept(Long i)
	{
		System.out.println("Long");
	}
}

public class MOLDemo18 
{
	public static void main(String[] args) 
	{
		Test14 t = new Test14();
		t.accept(12);
	}
}

//Here number will be executed.