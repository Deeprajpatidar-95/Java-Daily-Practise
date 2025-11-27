package com.method_chaning;

import java.util.Scanner;

public class MethodChaningDemo2 
{
	public static void main(String[] args) 
	{
		String s1 = "India is great";
		int lenght = s1.toUpperCase().length();
		System.out.println("Length is :"+lenght);
		
		System.out.println("--------------------------------");
		
		Scanner sc = new Scanner(System.in);  
		System.out.println("Enter  character :");
		
		char ch = sc.next().charAt(0);
		System.out.println(ch);
		
		System.out.println("--------------------------------");
		
		int []arr = {10,20,30};
		String name = arr.getClass().getName();
		System.out.println(name);
		sc.close();
	}
}
