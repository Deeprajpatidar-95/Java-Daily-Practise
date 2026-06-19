package com.bi_predicate;

import java.util.function.BiPredicate;

public class BiPredicateDemo1 
{
	public static void main(String[] args) 
	{
		BiPredicate<String, Integer> filter = (x,y) -> 
		{
			return x.length() == y;
		};
		
		boolean result = filter.test("Deep", 4);
		IO.println(result);
		
		result = filter.test("Khargone", 14);
		IO.println(result);
		
	}
}
