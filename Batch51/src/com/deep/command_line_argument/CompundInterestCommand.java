package com.deep.command_line_argument;

public class CompundInterestCommand {

	public static void main(String[] args) {
		double principal = Double.parseDouble(args[0]);
		double rate = Double.parseDouble(args[1]);
		int time = 3;
		double amount = principal*((1+rate/100)*(1+rate/100)*(1+rate/100));
		System.out.println("Amount after "+time+" years = "+amount);
	}

}
