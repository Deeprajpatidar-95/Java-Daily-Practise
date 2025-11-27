package com.array;

import java.util.Scanner;

public class CheckArrayIsEqualOrNot
{	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of Array:");
		int n = sc.nextInt();
		int arr1[] = new int[n];
		System.out.println("Enter first array :");
		for(int i=0; i<n; i++)
		{
			arr1[i] = sc.nextInt();
		}
		System.out.println("Enter size of the Secound array :");
		int m = sc.nextInt();
		int arr2[] = new int[m];
		System.out.println("Enter Second array :");
		for(int i=0; i<m; i++)
		{
			arr2[i] = sc.nextInt();
		}
		
		if(n!=m)
		{
			System.out.println("Arrays are not equal :");
			System.exit(0);
		}
		for(int i=0; i<arr1.length; i++)
		{
		   if(arr1[i]!=arr2[i])
			{
				System.out.println("Arrays are not equal :");
				System.exit(0);
			}
		}
		System.out.println("Arrays Are Equals :");
		sc.close();
	}
}
