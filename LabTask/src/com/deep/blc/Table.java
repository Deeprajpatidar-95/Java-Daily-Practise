package com.deep.blc;

public class Table 
{
	public static String printTable(int n)
	{
		String str = "";
		for(int i=1; i<=10; i++)
		{
			 str += n + " x " + i + " = " + (n * i) + "\n"; 
	    }
		return str;
	}
}