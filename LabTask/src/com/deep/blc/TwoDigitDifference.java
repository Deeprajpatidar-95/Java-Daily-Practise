package com.deep.blc;

public class TwoDigitDifference 
{
	public static int getDiffOfDigit(int num)
	{
		int a = num/10;
		int b = num%10;
		return a-b;
	}
}
