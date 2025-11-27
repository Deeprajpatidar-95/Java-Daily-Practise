package com.string_method;

public class CapacityMethod
{
	public static void main(String[] args) 
	{
		StringBuffer sb1 = new StringBuffer();
		System.out.println(sb1.capacity());
		
		System.out.println("------------------------------");
		
		StringBuffer sb2 = new StringBuffer(25);
		System.out.println(sb2.capacity());
		
		System.out.println("------------------------------");
		
		StringBuffer sb3 = new StringBuffer("Java");
		System.out.println(sb3.capacity());
		
		System.out.println("--------------");
		
		sb3.append(" is a platfrom dependent language :");
		System.out.println(sb3.capacity());
	}
}
