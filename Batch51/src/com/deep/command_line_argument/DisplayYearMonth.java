package com.deep.command_line_argument;

public class DisplayYearMonth {

	public static void main(String[] args) {
		int days = Integer.parseInt(args[0]); //300
		int years = days/365; //0
		int months = (days%365)/30; 
		int remainingdays = (days%365)%30;
		System.out.println(+years+":Years "+months+":Month " +remainingdays+"Days");
	}
}
