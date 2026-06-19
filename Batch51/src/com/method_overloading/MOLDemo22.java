package com.method_overloading;

class Test18
{
	public void accept(int ...s)
	{
		System.out.println("Var args");
	}
	public void accept(long x, long y)
	{
		System.out.println("Widening");
	}
}

public class MOLDemo22 
{
	 public static void main(String[] args) 
	 {
		 Test18 t = new Test18();
		 t.accept(12, 24);
	}
}
//wideing