package com.deep.elc;

import java.util.Scanner;

import com.deep.blc.TwoDigitsSum;

public class SumOfTwoDigit 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number : ");
		int sum = Integer.parseInt(sc.nextLine());
		System.out.println("Sum is : "+TwoDigitsSum.getSumOfDigit(sum));
		sc.close();
	}

}
