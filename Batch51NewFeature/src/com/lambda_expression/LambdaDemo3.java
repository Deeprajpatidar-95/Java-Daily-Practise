package com.lambda_expression;

interface Length
{
	int getLength(String str);
}

public class LambdaDemo3 
{
	public static void main(String[] args) 
	{
		Length length = str -> str.length();
		
		String name = IO.readln("Enter your name :");
		IO.println(length.getLength(name));
	}
}
