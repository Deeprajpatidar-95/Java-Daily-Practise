package com.string_logical;

import java.util.Scanner;

public class OccurrencesEachCharacter
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a String :");//a p p l e
		String str = sc.nextLine();
		
		char arr[] = str.toCharArray();
		System.out.println(arr.length);
		if(str.isEmpty())
		{
			System.out.println("Invalid");
			System.exit(0);
		}
		
		for(char i : arr)
		{
			int count =0 ;
			for(int j=0; j<arr.length; j++)
			{
				if(i==arr[j])
				{
					count++;
					arr[j]='*';
				}
			}
			if(i!='*')
			{
				System.out.println(i+" : "+count);
			}
		}
		sc.close();
	}
}




//public class OccurrencesEachCharacter
//{
//	public static void main(String[] args) 
//	{
//		Scanner sc = new Scanner(System.in);
//		
//		System.out.print("Enter a String :");//a p p l e
// 		String str = sc.nextLine();        //  0 1 2 3 4
//		//System.out.println(str.length());
//		
//		int [] arr = new int[256];
//		for(int i=0; i<str.length(); i++)
//		{
//			arr[str.charAt(i)]++;
//		}
//		
//		for(int i=0; i<256; i++)
//		{
//			if(arr[i]>0)
//			{
//				System.out.println((char)i +" = "+arr[i]);
//			}
//		}
//		sc.close();
//	}
//}
