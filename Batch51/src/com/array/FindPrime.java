package com.array;

import java.util.Scanner;

public class FindPrime 
{
	public static void findPrime(int arr[])
	{
		for(int i=0; i<arr.length; i++)
		{
			int c=0;
			for(int j=1; j<=arr[i]; j++)
			{
				if(arr[i]%j==0)
				{
					c++;
				}
			}
			if(c==2)
			{
				System.out.println("Prime number is :"+arr[i]);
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
		
		FindPrime.findPrime(arr);
		
		sc.close();
	}
}
 