package com.abstract_demo;

abstract class Alpha
{
	public abstract void show();
	public abstract void demo();
}

abstract class Beta extends Alpha
{
	@Override
	public void show()
	{
		IO.println("Show method is overriden in beta class...");
	}
}
class Gamma extends Beta 
{
	@Override
	public void demo()
	{
		IO.println("Demo method is overriden in Gamma class...");
	}
}

public class AbstractDemo5 
{
	public static void main(String[] args) 
	{
		Gamma g = new Gamma();
		g.show();
		g.demo();
	}
}




