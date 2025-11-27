package com.string_logical;

import java.util.Scanner;

public class CountCharDigitOrSpecial 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a String :");
		String str = sc.nextLine();
		
		int letter = 0;
		int digit=0;
		int special = 0;
		
		for(int i=0; i<str.length(); i++)
		{
			char c = str.charAt(i);
			if(c>='a' && c<='z' || c>='A' && c<='Z')
			{
				letter++;
			}
			else if(c>='0' && c<='9')
			{
				digit++;
			}
			else
			{
				special++;
			}
		}
		
		System.out.println("Letter :"+letter);
		System.out.println("Digit :"+digit);
		System.out.println("Special Character :"+special);
		sc.close();
	}
}
