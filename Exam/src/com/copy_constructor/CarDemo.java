package com.copy_constructor;

import java.util.Scanner;

public class CarDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Car Model :");
		String model = sc.nextLine();
		
		System.out.print("Enter Car Price :");
		double price = Double.parseDouble(sc.nextLine());
		
		System.out.print("Enter Car Power :");
		int power = Integer.parseInt(sc.nextLine());
		
		Car c1 = new Car(model, price, power);
		c1.display();
		
		Car c2 = new Car(c1);
		System.out.println("Enter Car Power :");
		int pow = Integer.parseInt(sc.nextLine());
		c2.setPower(pow);
		c2.display();
		sc.close();
	}
}
