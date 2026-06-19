package com.to_string;

class Alpha
{
	
}

public class ToStringDemo1 
{
	public static void main(String[] args) 
	{
		Alpha a  = new Alpha(); 
		IO.println(a.hashCode());  //2088051243
		
		
		IO.println(a.toString());
		IO.println(Integer.toHexString(2088051243));  
	}
}
