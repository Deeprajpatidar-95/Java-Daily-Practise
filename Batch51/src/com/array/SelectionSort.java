package com.array;

import java.util.Arrays;
import java.util.Scanner;

public class SelectionSort 
{
	public static void sortArray(int arr[])
	{
     for(int i=0; i<arr.length; i++)
     {
    	   	for(int j=i+1; j<arr.length; j++)
    	   	{
    	   		if(arr[i]>arr[j])
    	   		{
    	   			int t = arr[i];
    	   			arr[i] = arr[j];
    	   			arr[j] = t;
    	   		}
    	   	}
     }
	}
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Size of Array :");
		int n = sc.nextInt();
		
		int arr[] = new int[n];
		System.out.print("Enter " +n + " Element");
		for(int i=0; i<arr.length; i++)
		{
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Before Sort : "+Arrays.toString(arr));
		SelectionSort.sortArray(arr);
		System.out.println("After Sort : "+Arrays.toString(arr));
		sc.close();
	}
}
