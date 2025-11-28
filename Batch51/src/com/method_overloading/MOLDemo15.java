package com.method_overloading;

class Alpha1
{
}
class Beta1 extends Alpha1
{
}

class Test11
{
	public void accept(Alpha1 s)
	{
		System.out.println("Alphaa");
	}
	public void accept(Beta1 i)
	{
		System.out.println("Beta");
	}
}

public class MOLDemo15 
{
	 public static void main(String[] args) 
	 {
		 Test11 t =  new Test11();
		 t.accept(null);
	 }
}

//Here Beta will executed.
