package com.function;

import java.util.function.Function;

public class FunctionDemo1 
{
	public static void main(String[] args) 
	{
		Function<String,Integer> fn1 = str -> str.length();
		
		String cityName = IO.readln("Enter your city :");
		
		IO.println(cityName+" city length is :"+fn1.apply(cityName));
	}
}
