package com.string_logical;

import java.util.Scanner;

public class OccurrenceCounting 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a One String :");
		String str = sc.nextLine();
		
		System.out.print("Enter a Two String :");
		String str1 = sc.nextLine();
		
		char ch = str1.charAt(0);
		char []arr = str.toCharArray();
		int count=0;
		for(int i=0; i<str.length(); i++)
		{
			if(arr[i]==ch)
			{
				count++;
			}
		}
		System.out.println("Occurrence of "+ch+" = "+count);
		sc.close();
		
	}
}
