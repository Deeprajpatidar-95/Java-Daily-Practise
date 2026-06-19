package com.string_logical;

import java.util.Scanner;

public class CountLetter 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String :");
		 String str = sc.nextLine();
		 int uppercase = 0, lowercase = 0,digit=0,special=0;
		 
		 for(int i=0; i<str.length(); i++)
		 {
			 char ch = str.charAt(i);
			 if(Character.isUpperCase(ch))
			 {
				 uppercase++;
			 }
			 else if(Character.isLowerCase(ch))
			 {
				 lowercase++;
			 }
			 else if(Character.isDigit(ch))
			 {
				 digit++;
			 }
			 else
			 {
				 special++;
			 }
		 }
		 System.out.println("UpperCase Letter :"+uppercase);
		 System.out.println("LowerCase Letter :"+lowercase);
		 System.out.println(digit);
		 System.out.println(special);
		 sc.close();
	}
}
