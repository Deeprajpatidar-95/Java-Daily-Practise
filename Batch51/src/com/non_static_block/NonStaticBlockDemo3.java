package com.non_static_block;

class Sample
{
	public Sample()
	{
		System.out.println("No argument constructor");
	}
	{
		System.out.println("Non Static block");
	}
}

public class NonStaticBlockDemo3 
{
	public static void main(String[] args) 
	{
		Sample s1 = new Sample();
		System.out.println();
		Sample s2 = new Sample();
	}
}
