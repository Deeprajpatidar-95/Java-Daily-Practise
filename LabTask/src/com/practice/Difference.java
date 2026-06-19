package com.practice;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Difference 
{
   public static void main(String[] args)  throws Exception
   {
	   Scanner sc = new Scanner(System.in);
	   try(sc)
	   {
		   System.out.println("Enter age : ");
		   int age = sc.nextInt();
		   System.out.println("age is : "+age);
	   }
	   catch(InputMismatchException e)
	   {
		   System.out.println("Input not in proper format!!!");
	   }
   } 
}  
