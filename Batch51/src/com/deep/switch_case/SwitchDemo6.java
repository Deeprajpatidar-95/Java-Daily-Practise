package com.deep.switch_case;

import java.util.Scanner;

public class SwitchDemo6 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your performance grade [A/B/C] :");
		char grade = sc.next().toUpperCase().charAt(0);
		
		double salary = 40000;
		
		double bonus = switch(grade)
				{
		            case 'A' -> 
		            {
		            	System.out.println("Grade A Perfomer !!!");
		            	yield salary*0.20;
		            }
		            case 'B' -> 
		            {
		            	System.out.println("Grade B Perfomer !!!");
		            	yield salary*0.15;
		            }
		            case 'C' -> 
		            {
		            	System.out.println("Grade C Perfomer !!!");
		            	yield salary*0.10;
		            }
					default -> 0.0;
				};
				
				
				System.out.println("Your Bonus is :"+bonus);
				sc.close();
	}

}
