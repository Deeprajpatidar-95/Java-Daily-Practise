package com.composition;

import java.util.Scanner;

public class CompositionDemo1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Leptop Name is :");
		String name = sc.nextLine();
		
		System.out.print("Leptop Model is :");
		int model = Integer.parseInt(sc.nextLine());
		
		System.out.print("Leptop Price is :");
		double price = Double.parseDouble(sc.nextLine());
		
		Laptop l = new Laptop(name, model, price);
		l.display();
		sc.close();
	}
}
