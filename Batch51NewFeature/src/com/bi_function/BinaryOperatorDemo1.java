package com.bi_function;

import java.util.function.BinaryOperator;

public class BinaryOperatorDemo1 
{
	public static void main(String[] args) 
	{
		BinaryOperator<Integer> add = (a,b) -> a+b;
		IO.println(add.apply(3, 2));
		
		BinaryOperator<String> concate = (x,y) -> x.toUpperCase() + y.toUpperCase();
		IO.println(concate.apply("Java", " world"));
	}
}
