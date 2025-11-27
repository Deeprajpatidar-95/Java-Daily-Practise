package com.array;

import java.util.Scanner;

public class FrequencyOfElement 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of the Array :");
		int n = sc.nextInt();
		int arr[] = new int[n];
		for(int i=0; i<arr.length; i++)
		{
			arr[i] = sc.nextInt();
		}
		boolean b[] = new boolean[n];
		for(int i=0; i<arr.length; i++)
		{
			if(b[i])
			{
				continue;
			}
			int c=1;
			for(int j=i+1; j<arr.length; j++)
			{
				if(arr[i] == arr[j])
				{
					b[j] = true;
					c++;
				}
			}
			System.out.println("Element "+arr[i]+" Frequency "+c);
			sc.close();
		}
	}
}
