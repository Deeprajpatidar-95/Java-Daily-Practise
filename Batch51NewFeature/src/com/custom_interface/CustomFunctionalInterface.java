package com.custom_interface;

interface MyInterface<T,U,V,R>
{
	R myApply(T a, T b, T c);
}

public class CustomFunctionalInterface 
{
	public static void main(String[] args) 
	{
		MyInterface<Integer, Integer, Integer, String> customfn = (a,b,c) -> a+b+c+" ";
		
		IO.println(customfn.myApply(100, 200, 300));
	}
}
