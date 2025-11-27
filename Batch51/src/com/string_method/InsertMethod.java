package com.string_method;

public class InsertMethod 
{
	public static void main(String[] args) 
	{
		StringBuffer sb1 = new StringBuffer("Hello");
		sb1.insert(1, "JSE");
		System.out.println(sb1);
		
		System.out.println("------------------");
		
		StringBuilder sb2 = new StringBuilder("Hello");
		sb2.insert(2, "JEE");
		System.out.println(sb2);
	}
}
