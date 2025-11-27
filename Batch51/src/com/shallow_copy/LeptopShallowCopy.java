package com.shallow_copy;

import java.util.Scanner;

public class LeptopShallowCopy {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your brand name :");
		String brand = sc.nextLine();

		System.out.println("Enter Price :");
		double price = Double.parseDouble(sc.nextLine());

		Laptop lap1 = new Laptop(brand, price);
		System.out.println(lap1);

		Laptop lap2 = lap1;

		System.out.println("Enter your brand name :");
		String b = sc.nextLine();
		System.out.println("Enter Price :");
		double p = Double.parseDouble(sc.nextLine());;
		lap2.setBrand(b);
		lap2.setPrice(p);

		System.out.println("After modification through Setter");
		System.out.println(lap1);
		System.out.println(lap2);
		sc.close();
		 
	}
}
