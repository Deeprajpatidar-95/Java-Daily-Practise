package com.array;

import java.util.Arrays;
import java.util.Scanner;

public class MergeArray 
{
	public static int[] mergeArray(int[] arr1, int[] arr2 )
	{
		int crr [] = new int[arr1.length+arr2.length];
		for(int i=0; i<arr1.length; i++)
		{
			crr[i]=arr1[i];
		}
		for(int i=0; i<arr2.length; i++)
		{
			crr[i+arr1.length]=arr2[i];
		}
		return crr;
	}
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size of Array :");
		int s = sc.nextInt();
		int arr1[] = new int[s];
		
		System.out.print("Enter first Array :");
		for(int i=0; i<s; i++)
		{
			arr1[i] = sc.nextInt();
		}
		
		System.out.print("Enter Second Array :");
		int s1 = sc.nextInt();
		int arr2[] = new int [s1];
		for(int i=0; i<s1; i++)
		{
			arr2[i] = sc.nextInt();
		}
		int merger[] = mergeArray(arr1, arr2);
		System.out.println(Arrays.toString(merger));
		sc.close();
	}
}
