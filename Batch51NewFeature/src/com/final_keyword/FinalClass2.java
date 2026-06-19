package com.final_keyword;

final class Test
{
	private int data = 100;
	
	public Test(int data)
	{
		this.data = data;
		IO.println("Data value is :"+this.data);
	}	
	
}

public class FinalClass2 
{
	public static void main(String[] args) 
	{
		Test t = new Test(200);
	}
}
