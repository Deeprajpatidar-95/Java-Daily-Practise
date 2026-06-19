package com.final_keyword;

class A2
{
	final int a = 100;
	
	public void setData()
	{
		//a = 10; //error
		IO.println(a);
	}
}

public class FinalVariable1 
{
	public static void main(String[] args) 
	{
		A2 a = new A2();
		a.setData();
	}
}
