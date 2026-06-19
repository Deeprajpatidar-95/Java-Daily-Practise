package com.sealed_demo;

sealed class Bird permits Parrot, Peacock
{
	public void fly()
	{
		IO.println("Generic bird is flying...");
	}
}

non-sealed class Parrot extends Bird
{
	@Override
	public void fly ()
	{
		IO.println("Parrot bird is flying...");
	}
}

final class Peacock extends Bird
{
	@Override
	public void fly()
	{
		IO.println("Peacock bird is flying..");
	}
}

public class SealedDemo1 
{
	public static void main(String[] args) 
	{
		Bird b = new Bird();
		b = new Parrot();
		b.fly();
		
		
		b = new Peacock();
		b.fly();
	}
}
