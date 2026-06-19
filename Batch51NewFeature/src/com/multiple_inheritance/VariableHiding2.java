package com.multiple_inheritance;

interface A1
{
	default void m1()
	{
		IO.println("Default m1 method of interface A");
	}
}

class B1
{
	public void m1()
	{
		IO.println("Concrete M1 method of class B");
	}

}

class C1 extends B1 implements A1
{
}

public class VariableHiding2 
{
	public static void main(String[] args) 
	{
		C1 c = new C1();
		c.m1();
	}
}
