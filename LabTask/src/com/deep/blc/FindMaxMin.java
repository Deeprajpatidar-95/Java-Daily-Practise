package com.deep.blc;

public class FindMaxMin 
{
	public static String getMinMax(int num)
	{
		int min = 9, max=-9;
		if(num==0)
		{
			return "Invalid";
		}
		while(num!=0)
		{
			int r = num%10;
			if(max<r) max = r;
			if(min>r) min = r;
			num = num/10;
		}
		return "Min :"+min+", Max : "+max;
	}
}
