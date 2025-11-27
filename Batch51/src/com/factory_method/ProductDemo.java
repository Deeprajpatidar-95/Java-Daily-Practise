package com.factory_method;

import java.util.Scanner;

public class ProductDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		while(true)
		{
			System.out.print("Enter product id :");
			int id = Integer.parseInt(sc.nextLine());
			
			System.out.print("Enter product name :");
			String name = sc.nextLine();
			
			System.out.print("Enter product price :");
			double price = Double.parseDouble(sc.nextLine());
			
			Product p1 = Product.gerProductObject(id, name, price);
			System.out.println(p1);
			
			System.out.println("Do you want to continue [yes/no] :");
			String choice = sc.nextLine();
			
			if(choice.equalsIgnoreCase("no"))
			{
				break;
			}
			
		}
		sc.close();
	}
}
