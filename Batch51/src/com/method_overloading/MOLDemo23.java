package com.method_overloading;

class Test19
{
	public void accept(int x, long y)
	{
		System.out.println("int - long");
	}
	public void accept(long x, int y)
	{
		System.out.println("long - int");
	}
}

public class MOLDemo23 
{
	public static void main(String[] args) 
	{
		//Test19 t =  new Test19();
		//t.accept(12,33); //error
	}
}

//Here compilation error