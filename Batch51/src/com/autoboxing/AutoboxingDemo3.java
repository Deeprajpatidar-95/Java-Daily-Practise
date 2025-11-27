package com.autoboxing;

public class AutoboxingDemo3 
{
	public static void main(String[] args) 
	{
		byte b = 12;
		Byte b1 = Byte.valueOf(b);
		System.out.println("Byte Object :"+b1);
		
		System.out.println("-------------------------");
		short s = 17;
		Short s1 = Short.valueOf(s);
		System.out.println("Short Object :"+s1);
		System.out.println("-------------------------");
		
		int i = 90;
		Integer i1 = Integer.valueOf(i);
		System.out.println("Integer Object :"+i1);
		System.out.println("-------------------------");
		
		long l = 12;
		Long l1 = Long.valueOf(l);
		System.out.println("Long Object :"+l1);
		System.out.println("-------------------------");
		
		float f = 2.4f;
		Float f1 = Float.valueOf(f);
		System.out.println("Float Object :"+f1);
		System.out.println("-------------------------");
		
		double d = 90.90;
		Double d1 = Double.valueOf(d);
		System.out.println("Double Object :"+d1);
	}
}
