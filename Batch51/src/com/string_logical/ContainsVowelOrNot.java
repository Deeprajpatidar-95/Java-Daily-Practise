package com.string_logical;

import java.util.Scanner;

public class ContainsVowelOrNot 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a String :");
		String str = sc.nextLine();
		
		boolean vowels = false;
		for(char c : str.toLowerCase().toCharArray())
		{
			if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u')
			{
				vowels = true;
				break;
			}
		}
		if(vowels)
		{
			System.out.println("Contains Vowels ");
		}
		else
		{
			System.out.println("Does not Contains Vowels ");
		}
		sc.close();
	}
}
