package com.method_hideing;

class Super
{
	public static void m1()
	{
		IO.println("M1 Static method of super class");
	}
}
class Sub extends Super
{
}

public class MethodHideingDemo1 
{
	public static void main(String[] args) 
	{
		Sub sub = new Sub();
		sub.m1();
		
		IO.println("--------------------------");
		Sub.m1();
	}
}
