package com.deep.command_line_argument;

public class ShopkeeperTVCommandLine {

	public static void main(String[] args) {
		int tvprice = Integer.parseInt(args[0]);
		int profitpercent = tvprice*27/100;
		int gst = tvprice*5/100;
		int totalsellingprice = tvprice+profitpercent+gst;
		System.out.println("Total bill : "+totalsellingprice);
		
	}

}
