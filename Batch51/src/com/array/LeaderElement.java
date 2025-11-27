package com.array;

import java.util.Scanner;

public class LeaderElement 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter size of the Arrays :");
		int n = Integer.parseInt(sc.nextLine());
		int arr[] = new int[n];
		System.out.println("Enter "+ n +" Element");
		for(int i=0; i<arr.length; i++)
		{
			arr[i] = sc.nextInt();
		}
		
		for(int i=0; i<arr.length; i++)
		{
			int j;
			for( j=i+1; j<arr.length; j++)
			{
				if(arr[i]<=arr[j])
				{
					break;
				}
			}
			if(j==n)
			{
				System.out.println("Leader Element :"+arr[i]);
			}

		}
		sc.close();
	}
}
