package com.class_loading;

class Demo
{
	static 
	{
		System.out.println("SB");
	}
}

public class ReflectionAPI 
{
	public static void main(String[] args) throws Exception
	{
		Class.forName("com.class_loading.Demo");
	}
}
