package com.inheritance;

class Alpha1
{

	@Override
	public String toString() 
	{	
		return "Aplha";
	}
	
}

class Beta1 extends Alpha1
{
	@Override
	public String toString() 
	{	
		return "Beta";
	}
	
}

class Gamma extends Beta1
{
	@Override
	public String toString() 
	{
		return "Gamma";
		
	}
	
}

public class MethodOverridingDemo2 
{
	public static void main(String[] args) 
	{
		Gamma g = new Gamma();
		System.out.println(g.toString());
	}
}








