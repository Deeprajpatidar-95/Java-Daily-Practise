package com.deep.switch_case;

import java.util.Scanner;

public class SwitchDemo3 
{

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the language you want to learn :");
		String language = sc.next().toUpperCase();
		
		switch(language)
		{
			case "C" -> System.out.println("I want to learn C language");
			case "JAVA" -> System.out.println("I want to learn Java language");
			case "HTML" -> System.out.println("I want to learn HTMl language");
			case "CSS" -> System.out.println("I want to learn CSS language");
			default -> System.out.println("Language is not available");
		}
		sc.close();
	}

}
