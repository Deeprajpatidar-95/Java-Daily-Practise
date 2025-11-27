package com.string_method;

public class BytesMethod 
{
	public static void main(String[] args) 
	{
		String str = "ABCDEF";
		byte []arr = str.getBytes();
		
		for(byte b : arr)
		{
			System.out.println(b);
		}
	}
}
