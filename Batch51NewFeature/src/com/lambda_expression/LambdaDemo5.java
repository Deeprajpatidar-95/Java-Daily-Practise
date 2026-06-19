package com.lambda_expression;

interface Drawable1
{
	void draw();
}

public class LambdaDemo5 
{
	public static void main(String[] args) 
	{
		String type =  "Circle";
		//type = "Rectangle"; //Invalid [Local variable must be final]
		Drawable1 d = () -> IO.println("Drawing "+type);
		d.draw();
	}
}


//you can run this code on editplus
