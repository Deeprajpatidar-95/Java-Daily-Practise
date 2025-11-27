package com.deep.blc;

public class GetYearMonth 
{
	public static String getYearMonth(int days)
	{
		int year = days/365; 
		int months = (days%365)/30; 
		int din = (days%365)%30;
		return "Year = "+year+", Months = "+months+", Days = "+din+"";
	}
}
