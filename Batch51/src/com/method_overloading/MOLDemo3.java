package com.method_overloading;

class Alpha
{
//	 public void accept(int x)
//	{
//		System.out.println("Integer Type");
//	}
//	public void accept(long x)
//	{
//		System.out.println("Long Type");
//	}
}

class Beta extends Alpha
{
//	protected void accept(float x)
//	{
//		System.out.println("Float Type");
//	}
	public void accept(double x)
	{
		System.out.println("Double Type");
	}
}

public class MOLDemo3 
{
	public static void main(String[] args) 
	{
		Beta beta = new Beta();
		beta.accept(9);
	}
}
