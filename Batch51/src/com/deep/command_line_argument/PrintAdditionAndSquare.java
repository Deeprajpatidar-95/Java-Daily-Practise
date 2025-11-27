package com.deep.command_line_argument;

public class PrintAdditionAndSquare {

	public static void main(String[] args) {
		if(args.length==0)
		{
			System.out.println("Length is Zero");
		}
		else if(args.length==1)
		{
			int num = Integer.parseInt(args[0]);
			System.out.println("Square of "+num+" is : "+(num*num));
		}
		else if(args.length==2)
		{
			int num1 = Integer.parseInt(args[0]);
			int num2 = Integer.parseInt(args[1]);
			System.out.println("Addition is :"+(num1+num2));
		}
	 }

}
