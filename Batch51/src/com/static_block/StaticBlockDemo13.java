package com.static_block;

class Deep
{
	static 
	{
		 x=100;
		//System.out.println(x); //invalid
		System.out.println(Deep.x);
	}
	static int x;
}

public class StaticBlockDemo13 
{
	public static void main(String[] args) 
	{
		new Deep();
	}
}
