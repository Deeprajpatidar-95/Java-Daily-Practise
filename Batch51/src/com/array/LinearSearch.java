package com.array;

import java.util.Scanner;

public class LinearSearch 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of Array :");
		int size = sc.nextInt();
		int arr[] = new int[size];
		boolean flag = false;
		System.out.println("Enter "+ size +" Element");
		for(int i=0; i<arr.length; i++)
		{
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Enter Search Element :");
		int ele = sc.nextInt();
		for(int i=0; i<arr.length; i++)
		{
			
			if(arr[i] == ele)
			{
				System.out.println("Found at index "+i);
				flag=true;
				break;
			}
		}
		if(flag == false)
		{
			System.out.println("Not Found");
		}
		sc.close();
	}
}
