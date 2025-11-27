package com.string_logical;

import java.util.Scanner;

public class StringPalindrome 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String :");
		 String str = sc.nextLine();
		 
		 boolean isPalindrome = true;
		 for(int i=0; i<str.length()/2; i++)
		 {
			 if(str.charAt(i) != str.charAt(str.length()-i-1))
			 {
				 isPalindrome = false;
				 break;
			 }
		 }
		 if(isPalindrome)
		 {
			 System.out.println("String is a Palindrome");
		 }
		 else
		 {			 
			 System.out.println("String is not a Palindrome");
		 }
		 sc.close();
	}
}
