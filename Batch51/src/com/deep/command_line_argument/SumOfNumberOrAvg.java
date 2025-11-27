package com.deep.command_line_argument;

public class SumOfNumberOrAvg {

	public static void main(String[] args) {
		int x = Integer.parseInt(args[0]);
		int y = Integer.parseInt(args[1]);
		int z = Integer.parseInt(args[2]);
		double average;
		 int sum = x+y+z;
		 average = sum/3;
		 System.out.println("Total sum = "+sum);
		 System.out.println("Total Avg = "+average);
		
	}

}
