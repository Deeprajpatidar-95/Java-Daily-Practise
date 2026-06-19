package com.static_method_interface;

interface Alpha
{
	public static void m1()
	{
		IO.println("Static Method..");
	}
}

class Beta implements Alpha
{
	
}

public class StaticMethodDemo1 
{
	public static void main(String[] args) 
	{
//		Beta.m1(); //error
		//Beta b = new Beta();
//		b.m1(); //error
		
		Alpha.m1();
	}
}
