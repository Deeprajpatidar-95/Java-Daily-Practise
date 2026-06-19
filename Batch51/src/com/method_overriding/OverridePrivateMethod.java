package com.method_overriding;

class Super
{
	private void m1()
	{
		System.out.println("M1 Method of super class....");
	}
}

class Sub extends Super
{
	public void m1()
	{
		System.out.println("M1 method in Sub class...");
	}
}

public class OverridePrivateMethod 
{
	public static void main(String[] args) 
	{
		new Sub().m1();
	}
}
