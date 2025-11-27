package com.string_logical;

import java.util.Scanner;

public class RemoveCharacter
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");
		String str = sc.nextLine();
		
		System.out.println("Enter a character you want to remove :");
		char removeChar = sc.next().charAt(0);
		
		String result = "";
		
		for(int i=0; i<str.length(); i++)
		{
			if(str.charAt(i)!=removeChar)
			{
				result = result+str.charAt(i);
			}
		}
		
		if(result.isEmpty())
		{
			System.out.println("Empty");
		}
		else
		{
			System.out.println(result);
		}
		sc.close();
	}
}



//public class RemoveCharacter 
//{
//	public static void main(String[] args) 
//	{
//		Scanner sc = new Scanner(System.in);
//		
//		System.out.println("Enter a String :");
//		String str = sc.nextLine();
//		
//		System.out.println("Enter a character you want to remove :");
//		
//		char removeChar = sc.next().charAt(0);
//		
//		StringBuilder result = new StringBuilder();
//		
//		for(char c : str.toCharArray())	
//		{
//			if(c!=removeChar)
//			{
//				result.append(c);
//			}
//		}
//		System.out.println(result);
//		sc.close();
//	}
//}
