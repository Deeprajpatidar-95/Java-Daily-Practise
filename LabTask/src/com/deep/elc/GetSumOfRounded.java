package com.deep.elc;

import java.util.Scanner;

import com.deep.blc.RoundedSum;

public class GetSumOfRounded
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter x value");
		int a = Integer.parseInt(sc.nextLine());
		System.out.println("Enter y value");
		int b = Integer.parseInt(sc.nextLine());
		System.out.println("Enter z value");
		int c = Integer.parseInt(sc.nextLine());
		System.out.println("Rounded sum is : "+RoundedSum.sumOfRoundedValues(a, b, c));
		sc.close();
	}

}
