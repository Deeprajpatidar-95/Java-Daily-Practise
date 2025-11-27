package com.deep.oop;

import java.util.Scanner;

public class CarData 
{

	public static void main(String[] args) 
	{
		Car nexon = new Car();
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the car name :");
		String name = sc.next();
		System.out.print("Enter the model :");
		int model = sc.nextInt();
		System.out.print("Enter the color :");
		String color = sc.next();
		
		nexon.name = name;
		nexon.color = color;
		nexon.model = model;
		
		nexon.getCarInformation();
		nexon.drive();
		sc.close();
	}

}
