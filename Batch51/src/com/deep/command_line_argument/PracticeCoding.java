package com.deep.command_line_argument;

public class PracticeCoding {

	public static void main(String[] args) {
		int n = Integer.parseInt(args[0]);
		int temp=n;
		int count=0;
		int result = 0;
		while(temp!=0)
		{
			count++;
			n = n/10;
		}
		temp=n;
		while(temp!=0)
		{
			int r = temp%10;
			int power = 1;
			for(int i=1; i<=count; i++)
			{
				power = power*r;
			}
			result = result+power;
			temp = temp/10;
		}
		if(result==n)
		{
			System.out.println("Armstrong");
		}
		else
		{
			System.out.println("Not");
		}
	}

}
