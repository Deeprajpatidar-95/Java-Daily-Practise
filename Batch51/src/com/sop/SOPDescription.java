package com.sop;

class Test
{
	public static final String out;
	
	static
	{
		out  = new String("India");
	}
}

public class SOPDescription 
{
	public static void main(String[] args) 
	{
		System.out.println(Test.out.length());
	}
}
