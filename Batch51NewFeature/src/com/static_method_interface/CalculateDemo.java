package com.static_method_interface;

import com.static_method.Calculate;

public class CalculateDemo 
{
	public static void main(String[] args) 
	{
		var num1 = Integer.parseInt(IO.readln("Enter first number"));
	    var num2 = Integer.parseInt(IO.readln("Enter second number"));
		
		double sum = Calculate.doSum(num1, num2);
		IO.println("Sum is :"+sum);
		
		double cube = Calculate.getCube(5);
		IO.println("Cube is :"+cube);
	}
}
