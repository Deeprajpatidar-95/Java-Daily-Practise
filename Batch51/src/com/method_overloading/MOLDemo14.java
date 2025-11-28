package com.method_overloading;

class Test10
{
	public void accept(Object s)
	{
		System.out.println("Object");
	}
	public void accept(String s)
	{
		System.out.println("String");
	}
	public void accept(Integer i)
	{
		System.out.println("Integer");
	}
}

public class MOLDemo14 
{
	public static void main(String[] args) 
	{
		//Test10 t = new Test10();
		//t.accept(null); //error
	}
}

//Here we will get compilation error 
