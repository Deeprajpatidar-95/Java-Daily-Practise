package com.deep_copy;

import java.util.Scanner;

public class ProductDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter product price :");
		double price = Double.parseDouble(sc.nextLine());
		
		Product p1 = new Product();
		Product p2 = new Product();
		
		p1.setPrice(price);
		p1.getPrice();
		p2.setPrice(price);
		p2.getPrice();
		
		System.out.println(p1+ " : " +p2);
		
		
		System.out.println("Enter product price :");
		double pri = Double.parseDouble(sc.nextLine());
		p1.setPrice(p2.getPrice());
		System.out.println("After copy ");
		
		System.out.println(p1+ " : " +p2);
		
		p2.setPrice(pri);
//		
		System.out.println("After modification");
	 
		System.out.println(p1+ " : " +p2);
		sc.close();
	}
}
