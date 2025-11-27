package com.deep.blc;

public class Hotel 
{
	public static double calculateTotalAmount(int day, double roomRate)
	{
		double total = day*roomRate;
		return total;
	}
	public static double calculateDiscountedAmount(int day, double total)
	{
		if(day<=2)
		{
			return total;
		}
		else if(day<=4)
		{
			return total-(total*5/100);
		}
		else if(day<=9)
		{
			return total-(total*10/100);
		}
		else
		{
			return total-(total*20/100);
		}
	}
}
