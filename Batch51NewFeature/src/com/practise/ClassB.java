package com.practise;

public class ClassB extends ClassA
{
	void meth2()
	{
		IO.println("Meth2() Called");
	}
	
	ClassB()
	{
		super();
		IO.println("B Constructor");
		
	}
	
	ClassB(int a)
	{
		IO.println(a);
	}
	
	public static void main(String[] args) 
	{
		ClassB b = new ClassB();
		b.meth2();
		b.meth1();
	}
}
