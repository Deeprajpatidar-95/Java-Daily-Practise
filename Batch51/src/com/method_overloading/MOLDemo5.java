package com.method_overloading;

class Test1
{
	public void accept(int d)
	{
		System.out.println("Int");
	}
	public void accept(char d)
	{
		System.out.println("Char");
	}
}

public class MOLDemo5 
{
	public static void main(String[] args) 
	{
		Test1 t= new Test1();
		t.accept(6);
	}
}


//Here 6 is int type so int will be executed.[exact Match]