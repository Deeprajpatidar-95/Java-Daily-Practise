package com.string_logical;

import java.util.Scanner;

public class SortString 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a String :");
		String str = sc.nextLine();
		
		char []arr = str.toLowerCase().toCharArray();
		
		for(int i=0; i<arr.length; i++)
		{
			for(int j=i+1; j<arr.length; j++)
			{
				if(arr[i]>arr[j])
				{
					char t = arr[i];
					arr[i]=arr[j];
					arr[j]=t;
				}
			}
		}
		System.out.println(new String(arr));
		sc.close();
	}
}
