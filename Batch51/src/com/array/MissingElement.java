package com.array;

import java.util.Arrays;
import java.util.Scanner;

public class MissingElement 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of the Array :");
		int size = sc.nextInt();
		
		int arr[]  =new int[size];
		System.out.println("Enter the Element :");
		for(int i=0; i<arr.length; i++)
		{
			arr[i] = sc.nextInt();
		}
		
		MissingElement.sort(arr);
		System.out.println("Sorted Array :"+Arrays.toString(arr));
		MissingElement.print(arr);
		sc.close();
	}
		
		public static void sort(int brr[])
		{
			for(int i=0; i<brr.length; i++)
			{
				for(int j=i+1; j<brr.length; j++)
				{
					if(brr[i]>brr[j])
					{
						int t = brr[i];
						brr[i] = brr[j];
						brr[j] = t;
					}
				}
			}
		}
		
		public static void print(int arr[])
		{
			System.out.print("Missing Element :");
			for(int i=0; i<arr.length-1; i++)
			{
				for(int j=arr[i]+1; j<arr[i+1]; j++)
				{
					System.out.print(j+" ");
				}
			}
		}
}
