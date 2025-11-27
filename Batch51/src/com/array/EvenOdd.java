package com.array;

import java.util.Scanner;

public class EvenOdd 
{
	public static void getEvenOdd(int[] arr)
	{
		System.out.println("Even Num :");
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i]%2==0)
			{
				System.out.println(arr[i] +"");
			}
		}
		
		System.out.println();
		System.out.println("Odd Num :");
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i]%2!=0)
			{
				System.out.println(arr[i] +"");
			}
		}
	}
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size of Array :");
		int n = sc.nextInt();
		int arr[] = new int[n];
		
		System.out.println("Enter "+ n +" Element");
		for(int i=0; i<arr.length; i++)
		{
			arr[i] = sc.nextInt();
		}
		EvenOdd.getEvenOdd(arr);
		sc.close();
	}
}
