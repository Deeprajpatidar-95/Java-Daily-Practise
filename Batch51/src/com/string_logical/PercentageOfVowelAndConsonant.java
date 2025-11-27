package com.string_logical;

import java.util.Scanner;

public class PercentageOfVowelAndConsonant 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String :");
		String str = sc.nextLine().toLowerCase();
		
		int vowel=0;
		int consonant = 0;
		
		float len = str.length();
		
		for(int i=0; i<str.length(); i++)
		{
			char c = str.charAt(i);
			
			if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u')
			{
				vowel++;
			}
			else
			{
				consonant++;
			}
		}
		
		float v = (vowel/len)*100;
		float c = (consonant/len)*100;
		
		System.out.printf("Vowles: %.2f%%\n",v);
		System.out.printf("Consonants: %.2f%%\n",c);
		sc.close();
		
	}
}
