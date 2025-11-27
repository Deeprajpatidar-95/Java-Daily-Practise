package com.deep.oop;
//ELC
import java.util.Scanner;

public class DogDemo 
{

	public static void main(String[] args)
	{
		Dog tommy = new Dog();
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a age : ");
		int age = sc.nextInt();
		System.out.print("Enter the height : ");
		double height = sc.nextDouble();
		System.out.print("Enter the name : ");
		String name = sc.next();
		
		
		tommy.age = age;
		tommy.height = height;
		tommy.name = name;
		
		
		tommy.getDogInformation();
		tommy.bark();
		sc.close();
	}

}
