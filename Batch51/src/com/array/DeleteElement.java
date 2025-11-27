package com.array;

import java.util.Arrays;
import java.util.Scanner;

public class DeleteElement 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size of the Array :");
		int size = sc.nextInt();
		int arr[] = new int[size];
		
		System.out.println("Enter the Element :");
		for(int i=0; i<arr.length; i++)
		{
			arr[i] = sc.nextInt();
		}
		
		System.out.print("Enter the Delete Element :");
		int ele = sc.nextInt();
		arr  = deleteEle(arr, ele);
		System.out.println(Arrays.toString(arr));
		sc.close();
	}
	
	public static int[] deleteEle(int arr[], int ele)
	{
		int c=0; 
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i]==ele)
			{
				c++;
			}
		}
		int brr[] = new int[arr.length-c];
		int x=0;
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i]!=ele)
			{
				brr[x++]=arr[i];
			}
		}
		return brr;
	}
}
