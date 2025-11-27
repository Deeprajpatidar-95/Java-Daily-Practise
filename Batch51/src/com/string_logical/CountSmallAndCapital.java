package com.string_logical;

import java.util.Scanner;

public class CountSmallAndCapital 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);  
		System.out.print("Enter a String :");
		String str = sc.nextLine();
		
		int cap=0;
		int small=0;
		
		for(int i=0; i<str.length(); i++)
		{
			char c = str.charAt(i);
			if(c>='A' && c<='Z')
			{
				cap++;
			}
			else if(c>='a' && c<='z')
			{
				small++;
			}
		}
		System.out.println("Small Letter :"+small);
		System.out.println("Capital letter :"+cap);
		sc.close();
	}
}
