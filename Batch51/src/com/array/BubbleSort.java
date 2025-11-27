package com.array;

import java.util.Arrays;
import java.util.Scanner;

public class BubbleSort
{
	public static void sortArray(int brr[])
	{
		for(int i=0; i<brr.length; i++)
		{
			for(int j=0; j<brr.length-i-1; j++)
			{
				if(brr[j]>brr[j+1])
				{
					int t = brr[j];
					brr[j] = brr[j+1];
					brr[j+1] = t;
				}
			}
		}
	}
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size of array :");
		int n = sc.nextInt();
		int arr[] = new int[n];
		System.out.println("Enter "+ n +" element");
		for(int i=0; i<n; i++)
		{
			arr[i] = sc.nextInt();
		}
		System.out.println("Before Sort : "+Arrays.toString(arr));
		BubbleSort.sortArray(arr);
		System.out.println("After Sort : "+Arrays.toString(arr));
		sc.close();
	}
}
