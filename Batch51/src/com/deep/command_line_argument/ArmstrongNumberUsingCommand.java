package com.deep.command_line_argument;

public class ArmstrongNumberUsingCommand {

	public static void main(String[] args) {
		int n = Integer.parseInt(args[0]);
		int num=n;
		int count=0,result=0; //3
		while(num!=0) 
		{
			count++;
			num = num/10;
		}
		num=n;
		while(num!=0) //15
		{
			int rem = num%10; //5
			int power = 1;
			for(int i=1; i<=count; i++) {
				power = power*rem; //50
			}
			result = result+power; //18
			num = num/10;
		}
		if(result==n)
		{
			System.out.println("Armstrong number");
		}
		else 
		{
			System.out.println("Not Armstrong Number");
		}
	}

}
