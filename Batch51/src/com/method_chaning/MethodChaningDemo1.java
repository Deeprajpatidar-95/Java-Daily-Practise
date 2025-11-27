package com.method_chaning;

public class MethodChaningDemo1
{
	public static void main(String[] args) 
	{
		String str = "INDIA";
		char ch = str.concat(" is Great").toLowerCase().charAt(1);
		System.out.println(ch);
	}
}
