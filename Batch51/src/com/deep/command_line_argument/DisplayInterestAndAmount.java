package com.deep.command_line_argument;

public class DisplayInterestAndAmount {

	public static void main(String[] args) {
		int principal = Integer.parseInt(args[0]);
	    float rate = Float.parseFloat(args[1]);
		int time = Integer.parseInt(args[2]);
		float interest = principal*rate*time/100;
		System.out.println("Total amount is :"+interest);
		
	}

}
