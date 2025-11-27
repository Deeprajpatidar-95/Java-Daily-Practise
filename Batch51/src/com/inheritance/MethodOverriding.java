package com.inheritance;

class Alpha
{
	public void show()
	{
		System.out.println("Alpha Class Show method ");
	}
}

class Beta extends Alpha
{
	public void show()
	{
		System.out.println("Beta Class Show method ");
		super.show();
	}
}

public class MethodOverriding 
{
	public static void main(String[] args) 
	{
		Beta beta = new Beta();
		beta.show();
	}
}
