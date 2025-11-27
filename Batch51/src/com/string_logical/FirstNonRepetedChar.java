package com.string_logical;

import java.util.Scanner;

public class FirstNonRepetedChar 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a String :");
		String str = sc.nextLine();
		//System.out.println(str.length());
		
		char result = 0;
		for(int i=0; i<str.length(); i++)
		{
			char c = str.charAt(i);
			boolean uniq = true;
			
			for(int j=0; j<str.length(); j++)
			{
				if(i!=j && str.charAt(j)==c)
				{
					uniq = false;
					break;
				}
			}
			if(uniq)
			{
				result = c;
				break;
			}
		}
		if(result != 0)
		{
			System.out.println("First non-repeated char is: "+result);
		}
		else
		{
			System.out.println("No non-repeated character found");
		}
		sc.close();
	}
}
