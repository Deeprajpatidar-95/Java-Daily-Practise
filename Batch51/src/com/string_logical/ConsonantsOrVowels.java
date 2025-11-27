package com.string_logical;

import java.util.Scanner;

public class ConsonantsOrVowels 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String :");
		 String str = sc.nextLine();
		 
		 int vowel = 0, consonant = 0;
		 for(int i=0; i<str.length(); i++)
		 {
			 char c = str.toLowerCase().charAt(i);
			 
			 if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u')
			 {
				 vowel++;
			 }
			 else
			 {
				 consonant++;
			 }
		 }
		 System.out.println("Vowels :"+vowel);
		 System.out.println("Consonants :"+consonant);
		 sc.close();
	}
}
