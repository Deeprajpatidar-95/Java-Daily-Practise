package com.elc;

import java.util.Scanner;

import com.blc.Product;

public class ProductDemo 
{
	public static void main(String[] args) 
	{
		Product mobile = new Product();
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter product ID :");
		int id = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Product Name :");
		String name = sc.nextLine();
		
		System.out.print("Enter Product Price :");
		double price = Double.parseDouble(sc.nextLine());
		
		mobile.setProductDetails(id, name, price);
		
		System.out.println("--------------Product Details--------------");
		System.out.println(mobile);
		
		mobile.calculateDiscount();
		sc.close();
	}
}
