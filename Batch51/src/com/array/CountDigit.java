package com.array;

import java.util.Scanner;

public class CountDigit 
{
	public static void getCount(int[] arr)
	{
		for(int i=0; i<arr.length; i++)
		{
			long n = arr[i];
			int c=0;
			while(n!=0)
			{
				c++;
				n=n/10;
			}
			System.out.println(arr[i]+ " = "+c);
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
		CountDigit.getCount(arr);
		sc.close();
	}
}
