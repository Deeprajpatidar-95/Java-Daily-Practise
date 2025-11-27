package com.static_block;

public class StaticBlockDemo9
{
	final static int x;
	static 
	{
		m1();
		x=15;
	}
	public static void m1()
	{
		System.out.println("Default value of x is :"+x);
	}
	public static void main(String[] args) 
	{
		System.out.println("After initialization :"+StaticBlockDemo9.x);
	}

}
