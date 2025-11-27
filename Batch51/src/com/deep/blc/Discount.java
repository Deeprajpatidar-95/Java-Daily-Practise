package com.deep.blc;

public class Discount 
{
	public static double calculateDiscount(double billAmount)
	{
		if(billAmount>=5000)
		{
			 return billAmount-(billAmount*20/100);
		}
		else if(billAmount>=3000)
		{
			 return  billAmount-(billAmount*15/100);
		}
		else if(billAmount>=1000)
		{
			 return billAmount-(billAmount*10/100);
		}
		else
		{
		     return billAmount-(billAmount*5/100);
		}
	}
}
