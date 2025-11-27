package com.deep.blc;

public class FindCircle 
{
	public static String getArea(double radius)
	{
		if(radius<=0)
		{
			return ""+0;
		}
		else
		{
			final double PI = 3.141;
			double area = PI * radius * radius;
			return ""+area;
		}
	}
}
