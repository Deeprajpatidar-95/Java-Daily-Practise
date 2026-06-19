package com.bi_function;

import java.util.function.BiFunction;

public class BiFunctionDemo1 
{
	public static void main(String[] args) 
	{
		BiFunction<String, String, String> concateStrings = (str1, str2) -> str1+str2;
		
		String result = concateStrings.apply("Hello", "Java");
		IO.println(result);
		
		BiFunction<String, String, Integer> calculateLength = (str1, str2) -> str1.length() + str2.length();
		
		Integer result1 = calculateLength.apply("Hello", "Java");
		IO.println(result1);
	}
}
