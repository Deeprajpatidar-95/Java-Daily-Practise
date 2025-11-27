package com.deep.elc;

import java.util.Scanner;

import com.deep.blc.GetYearMonth;

public class FindYearMonth 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a days : ");
		int days = sc.nextInt();
		System.out.println("Total is : "+GetYearMonth.getYearMonth(days));
		sc.close();
	}

}
