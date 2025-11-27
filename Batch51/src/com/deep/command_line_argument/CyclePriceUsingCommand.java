package com.deep.command_line_argument;

public class CyclePriceUsingCommand {

	public static void main(String[] args) {
		int cycleprice = Integer.parseInt(args[0]);
		int spend = Integer.parseInt(args[1]);
		int repairs = Integer.parseInt(args[2]);
		int accessories = Integer.parseInt(args[3]);
		int profit = Integer.parseInt(args[4]);
		int totalsellingprice = cycleprice+spend+repairs+accessories+profit;
		System.out.println("Total Selling price of cycle :"+totalsellingprice);
		
	}

}
