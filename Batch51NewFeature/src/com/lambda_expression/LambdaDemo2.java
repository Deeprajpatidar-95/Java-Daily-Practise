package com.lambda_expression;

interface Calculate
{
	void doSum(int x, int y);
}

public class LambdaDemo2 
{
	public static void main(String[] args) 
	{
		Calculate c = (x,y) -> IO.println("Sum is :"+(x+y));
		
		int x = Integer.parseInt(IO.readln("Enter x value "));
		int y = Integer.parseInt(IO.readln("Enter y value "));
		c.doSum(x, y);
	}
}
