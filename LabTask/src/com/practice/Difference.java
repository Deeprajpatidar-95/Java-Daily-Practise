package com.practice;

import java.util.Scanner;

public class AddOneUtilNumber
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		 System.out.print("Enter a number: ");
	     int n = Integer.parseInt(sc.nextLine());
	     
	     int d,c=0;
	     while(n!=0)
	     {
	    	  d = n%10;
	    	  if(d==0)
	    	  {
	    		  c++;
	    	  }
	    	  n/=10;
	     }
	     System.out.println(c);
	    
	     
	}
}
