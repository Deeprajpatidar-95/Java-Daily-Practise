package com.static_block;

class Test1
{
	public static final Test1 t1 = new Test1();
	
	static 
	{
		System.out.println("Static block");//3
	}
	{
		System.out.println("Non Static block");//1
	}
	
	Test1()
	{
		System.out.println("No argument constructor");//2
	}
}

public class StaticBlockDemo10 
{

	public static void main(String[] args) 
	{
		new Test1();
	}

}
