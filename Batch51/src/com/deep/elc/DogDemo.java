package com.deep.elc;
import java.util.Scanner;

import com.deep.blc.Dog;

public class DogDemo
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Dog name :");
		String name = sc.nextLine();
		
		System.out.print("Enter Dog color :");
		String color = sc.nextLine();
		
		System.out.print("Enter Dog Height :");
		double height = Double.parseDouble(sc.nextLine());
		
		System.out.print("Enter Dog Age :");
		int age = Integer.parseInt(sc.nextLine());
		
		Dog tommy = new Dog(name, color, height, age);
		
		System.out.println("--------Dog Details---------");
		System.out.println(tommy);
		sc.close();
	}
}
