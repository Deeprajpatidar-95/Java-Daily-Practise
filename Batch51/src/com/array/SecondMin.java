package com.array;

import java.util.Scanner;

public class SecondMin 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of array :");
		int n = sc.nextInt();
		int arr[] = new int[n];
		
		System.out.println("Enter "+ n +" Element");
		for(int i=0; i<arr.length; i++)
		{
			arr[i] = sc.nextInt();
		}
		
		for(int i=0; i<arr.length; i++)
		{
			for(int j=0; j<arr.length; j++)
			{
				if(arr[i]>arr[j])
				{
					int t = arr[i];
					arr[i] = arr[j];
					arr[j] = t;
				}
			}
		   if(arr[i]==arr[arr.length-1])
		{
			System.out.println("Second Min not found");
			break;
		}
		else
		{
			for(int k=0; k<arr.length; k++)
			{
				if(arr[k] != arr[k+1])
				{
					System.out.println("Second Min = "+arr[k+1]);
					break;
				}
			}
		}
		}
		sc.close();
	}
}
