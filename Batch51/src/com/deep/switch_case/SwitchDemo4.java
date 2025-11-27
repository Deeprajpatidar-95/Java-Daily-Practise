package com.deep.switch_case;

import java.util.Scanner;

public class SwitchDemo4 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter animal name :");
		String animal = sc.next().toLowerCase();
		
		switch(animal)
		{
		case "dog", "cat", "cow", "sheep" -> System.out.println("It is domestic animal");
		case "lion", "tiger", "elephent", "wolf" ->
		{
			System.out.println("It is a wild animal");
		}
		default -> System.out.println("Unknown Animal");
		}
		sc.close();
	}

}
