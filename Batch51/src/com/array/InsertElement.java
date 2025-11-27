package com.array;

import java.util.Arrays;
import java.util.Scanner;

public class InsertElement
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of the Array :");
		int size = sc.nextInt();
		
		int arr[] = new int[size];
		System.out.println("Enter Element :");
		for(int i=0; i<arr.length; i++)
		{
			arr[i] = sc.nextInt();
		}
		System.out.println("Enter the insert Element :");
		int ele = sc.nextInt();
		arr = insertEle(arr, ele);
		System.out.println(Arrays.toString(arr));
		sc.close();
	}
	
	public static int[] insertEle(int arr[], int ele)
	{
		int brr[] = new int[arr.length+1];
		for(int i=0; i<arr.length; i++)
		{
			brr[i] = arr[i];
		}
		brr[brr.length-1]=ele;
		return brr;
	}
}
