package com.predicate;

import java.util.function.Predicate;

public class PredicateDemo3 
{
	public static void main(String[] args) 
	{
		Predicate<String> p1 = name -> name.equals("Deep");
		
		String name = IO.readln("Enter name :");
		IO.println("Are you Deep :"+p1.test(name));
	}
}
