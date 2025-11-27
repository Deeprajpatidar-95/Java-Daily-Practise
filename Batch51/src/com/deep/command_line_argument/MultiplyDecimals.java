package com.deep.command_line_argument;

public class MultiplyDecimals {

	public static void main(String[] args) {
		double num = Double.parseDouble(args[0]);
		double mul=1;
		for(int i=0; i<args.length; i++)
		{
			 num = Double.parseDouble(args[i]);
			mul = mul*num;
		}
		System.out.println("Multiplication Result = "+mul);
	}

}
