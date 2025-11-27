package com.deep.command_line_argument;

public class PrimeNumber {

	public static void main(String[] args) {
		int num = Integer.parseInt(args[0]);//5
		int count = 0;
		for(int i=1; i<=num; i++)
		{
			if(num%i==0)
			{
				count++;
			}
		}
		if(count==2)
		{
			System.out.println("Prime no");
		}
		else
		{
			System.out.println("Not Prime num");
		}
	}

}
