package com.string_logical;

import java.util.Scanner;

public class DuplicateCharacter
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a string :");
		String str = sc.nextLine();
		
		char []arr = str.toCharArray();
		
		System.out.println("Duplicate Character :");
		for(int i=0; i<str.length(); i++)
		{
			if(arr[i]!='@')
			{
				int c=1;
				for(int j=i+1; j<str.length(); j++)
				{
					if(arr[i]==arr[j])
					{
						arr[j]='@';
						c++;
					}
				}
				if(c>1)
				{
					System.out.println(arr[i]+" = "+c);
				}
			}
		}
		sc.close();
	}
}

//public class DuplicateCharacter 
//{
//	public static void main(String[] args) 
//	{
//		Scanner sc = new Scanner(System.in);
//		
//		System.out.println("Enter a String :");
//		String str = sc.nextLine();
//		int count=0;
//		char []arr = str.toCharArray();
//		for(int i=0; i<str.length(); i++)
//		{
//			for(int j=i+1; j<str.length(); j++)
//			{
//				if(arr[i]==arr[j])
//				{
//					System.out.println("Duplicate character is :"+arr[j]+" ");
//					count++;
//					break;
//				}
//			}
//		}
//		System.out.println("Total Nuber of Duplicate char is :"+count);
//		sc.close();
//	}
//}
