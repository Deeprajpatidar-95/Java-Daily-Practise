package com.deep.command_line_argument;

public class ElectricityBillUsingCommand {
 
	public static void main(String[] args) {
		int unit = Integer.parseInt(args[0]);
		double bill=0;
		if(unit<=100)
		{
			 bill = 160;
		}
		else if(unit<=250)
		{
			 bill = 160 + (unit-100)*1.0;
		}
		else if(unit<=251)
		{
		 	 bill = 160 + (150*1.0)+ (unit-250)*1.2;
		}
		System.out.println("Electricity Bill :"+bill);
	}

}
