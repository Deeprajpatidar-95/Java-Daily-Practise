package com.array;

import java.util.Arrays;
import java.util.Scanner;

public class nNumPrime 
{
	public static int[] getPrime(int n)
	{
		int arr[] = new int[n];
		int x= 0;
		for(int i=0; x<n; i++)
		{
			int c=0;
			for(int j=1; j<=i; j++)
			{
				if(i%j==0)
				{
					c++;
				}
			}
			if(c==2)
			{
				arr[x] = i;
				x++;
			}
		}
		return arr;
	}
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a  number :");
		int n = sc.nextInt();
		int[] prime = getPrime(n);
		System.out.println(Arrays.toString(prime));
		sc.close();
		
	}
}
