package com.elc;

import java.util.Scanner;

import com.blc.Vehicle;

public class VehicleDemo 
{
	public static void main(String[] args) 
	{
		Vehicle bike = new Vehicle();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Vehicle ID :");
		int id = Integer.parseInt(sc.nextLine());
		
		System.out.println("Enter Vehicle Name :");
		String name = sc.nextLine();
		
		System.out.println("Enter Vehicle Price :");
		double price = Double.parseDouble(sc.nextLine());
		
		bike.setVechicleData(id, name, price);
		
		System.out.println("------------Vehicle Details------------");
		System.out.println(bike);
		
		bike.calculateTax();
		sc.close();
	}
}
