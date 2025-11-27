package com.array;

import java.util.*;

public class RemoveDuplicate 
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of the array :");
		int n = sc.nextInt();
		int arr[] = new int[n];
		for(int i=0; i<arr.length; i++)
		{
			arr[i] = sc.nextInt();
		}
		
		for(int i=0; i<arr.length; i++)
		{
			arr = Arrays.stream(arr).distinct().toArray();
		}
		System.out.println(Arrays.toString(arr));
		sc.close();
	}
}
