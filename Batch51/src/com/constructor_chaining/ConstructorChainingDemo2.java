package com.constructor_chaining;

class Ab
{
	public Ab()
	{
		System.out.println("A class constructor :");
	}
}
class Bc extends Ab
{
}

class C extends Bc
{
	public C()
	{
		System.out.println("C class constructor :");
	}
}

public class ConstructorChainingDemo2 
{
	public static void main(String[] args) 
	{
		//C c =  new C();
	}
}
