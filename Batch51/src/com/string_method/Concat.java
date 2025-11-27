package com.string_method;

public class Concat {

	public static void main(String[] args) 
	{
		String s1 = "Data";
		String s2 =  "Base";
		String s3 = s1.concat(s2);
		System.out.println(s3);
		
		String s4 = "James";
		String s5 = " Gosling";
		String s6 = s4+s5;
		System.out.println(s6);
		
		String s7 = "Naresh";
		System.out.println(s7.concat(" Technology"));
	}

}
