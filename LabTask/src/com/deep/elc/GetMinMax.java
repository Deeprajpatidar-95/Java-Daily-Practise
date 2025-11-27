package com.deep.elc;

import java.util.Scanner;

import com.deep.blc.FindMaxMin;

public class GetMinMax 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the num : ");
		int num = sc.nextInt();
		System.out.println(FindMaxMin.getMinMax(num));
		sc.close();
	}

}
