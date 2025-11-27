package com.deep.blc;

public class TwoDigitsSum 
{
	public static int getSumOfDigit(int x)
	{
		int a = x%10;
		int b = x/10;
		return a+b;
	}
}
