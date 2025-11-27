package com.string_logical;

import java.util.Scanner;

public class StringDigitOrNot 
{
	public static void main(String[] args) 
	{
         Scanner sc = new Scanner(System.in);
         System.out.print("Enter a String :");
		 String str = sc.nextLine();
		 
		 boolean digit = false;
		 for(int i=0; i<str.length(); i++)
		 {
			 if(Character.isDigit(str.charAt(i)))
			 {
				 digit = true;
				 break;
			 }
		 }
		 if(digit)
		 {
			 System.out.println("The String contains Digit");
		 }
		 else
		 {
			 System.out.println("The String does not contains Digit");
		 }
		 sc.close();

	}
}
