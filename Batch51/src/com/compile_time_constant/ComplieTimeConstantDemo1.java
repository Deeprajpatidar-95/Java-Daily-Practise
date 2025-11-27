package com.compile_time_constant;

class Sample
{
	public static final int a=100;
	
	static 
	{
		System.out.println("SB");
	}
}

public class ComplieTimeConstantDemo1
{
	public static void main(String[] args) 
	{
		System.out.println(Sample.a);
	}
}
