package com.multiple_inheritance;

interface Alpha
{
	void m1();
}

interface Beta
{
	void m1();
}

class Implementer1 implements Alpha, Beta
{
	@Override
	public void m1()
	{
		System.out.println("M1 is possible...");
	}
}

public class MultipleIntheritanceDemo1 
{
	public static void main(String[] args) 
	{
		new Implementer1().m1();
	}
}
