package com.deep.switch_case;

import java.util.Scanner;

public class SwitchDemo5 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your subject grade [A/B/C/D/E] :");
		char grade = sc.next().toUpperCase().charAt(0);
		
		String result = switch(grade)
		{
		case 'A', 'B' -> "Excellent";
		case 'C' -> "Very Good";
		case 'D' -> "Good";
		case 'E' -> "Average";
		default -> "Invalid";
		};
		System.out.println("Your Grade is :"+result);
		sc.close();
	}

}
