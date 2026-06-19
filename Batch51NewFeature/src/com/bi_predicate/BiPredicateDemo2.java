package com.bi_predicate;

import java.util.function.BiPredicate;

public class BiPredicateDemo2 
{
	public static void main(String[] args) 
	{
		BiPredicate<Integer, Integer> isSumEven = (a,b) -> (a+b)%2==0;
		IO.println(isSumEven.test(2, 5));
		IO.println(isSumEven.test(5, 7));
	}
}
