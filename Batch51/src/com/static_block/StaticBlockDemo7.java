package com.static_block;

class Demo2
{
	static 
	{
		i=100;
		//System.out.println(i); //Illegal forward refrence
		System.out.println(Demo2.i);
	}
	static int i;
}

public class StaticBlockDemo7 {

	public static void main(String[] args) 
	{
		System.out.println(Demo2.i);
	}

}
