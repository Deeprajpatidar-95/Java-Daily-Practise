package com.string_logical;

import java.util.Scanner;

public class OccurrencesEachCharacter
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a String :");//a p p l e
 		String str = sc.nextLine();        //  0 1 2 3 4
		//System.out.println(str.length());
		
		int [] arr = new int[256];
		for(int i=0; i<str.length(); i++)
		{
			arr[str.charAt(i)]++;
		}
		
		for(int i=0; i<256; i++)
		{
			if(arr[i]>0)
			{
				System.out.println((char)i +" = "+arr[i]);
			}
		}
		sc.close();
	}
}
