package com.multiple_inheritance;

 interface Alpha1
{
	default void m1()
	{
		IO.println("Aplha inteface Method..");
	}
}

interface Beta1
{
	default void m1()
	{
		IO.println("Beta interface Method...");
	}
}

class Implementer implements Alpha1, Beta1
{
	@Override
	public void m1()
	{
		Alpha1.super.m1();
		Beta1 .super.m1();
		IO.println("MI is Possible by using default method also...");
		
	}
}

public class MultipleInheritanceDemo2
{
	public static void main(String[] args) 
	{
		new Implementer().m1();
	}
}