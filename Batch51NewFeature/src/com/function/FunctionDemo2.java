package com.function;

import java.util.function.Function;

public class FunctionDemo2 
{
	public static void main(String[] args) 
	{
		Function<String, Boolean> fn2 = str -> str.startsWith("D");
		
		var name = IO.readln("Enter your name : ");
		IO.println("Is "+name+" Starts with character D : "+fn2.apply(name));
	}
}
