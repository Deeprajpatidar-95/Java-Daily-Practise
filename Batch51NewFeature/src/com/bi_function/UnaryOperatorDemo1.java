package com.bi_function;

import java.util.function.UnaryOperator;

public class UnaryOperatorDemo1 
{
	public static void main(String[] args) 
	{
		UnaryOperator<Integer> square = x -> x*x;
		IO.println(square.apply(5));
		
		UnaryOperator<String> concate = str -> str.concat("base");
		IO.println(concate.apply("Data"));
	}
}
