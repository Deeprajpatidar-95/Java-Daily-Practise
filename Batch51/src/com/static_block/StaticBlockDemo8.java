package com.static_block;

public class StaticBlockDemo8 {
	
	static 
	{
		System.out.println("Static blocks");
		//return;  // it is not allowed static block or non static block both
	}

	public static void main(String[] args) 
	{
		System.out.println("Main Method");
	}

}
