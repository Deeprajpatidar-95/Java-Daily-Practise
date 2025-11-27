package com.deep.command_line_argument;

public class OperationCommandLine {

	public static void main(String[] args) {
		
		int sum =0, product=1;
		if(args.length==0)
		{
			System.out.println("No arguments Provided");
		}
		else if(args.length==1)
		{
			int num =  Integer.parseInt(args[0]);
			System.out.println("Square is :"+num*num);
		}
		else if(args.length==2)
		{
			
			for(int i=0; i<args.length; i++)
			{
				int number = Integer.parseInt(args[i]);
				sum = sum+number;
				product = product*number;
			}
			System.out.println("Sum ="+sum);
			System.out.println("Product = "+product);

		}
		else
		{
			for(int i=0; i<args.length; i++)
			{
				int number = Integer.parseInt(args[i]);
				sum = sum+number;
			}
			System.out.println("Total sum ="+sum);
		}
	}

}
