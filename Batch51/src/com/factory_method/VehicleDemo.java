package com.factory_method;

import java.util.Scanner;

public class VehicleDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Vehcile Type :");
		String VehicleType = sc.nextLine();
		
		System.out.print("Enter Model Name :");
		String modelName = sc.nextLine();
		
		System.out.print("Enter Engine Capacity(in CC) :");
		int engineCapacity = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Base Price :");
		double basePrice = Double.parseDouble(sc.nextLine());
		
		Vehicle v1 = Vehicle.getVehicleObject(modelName, engineCapacity, basePrice, VehicleType);
		System.out.println();
		System.out.println("Vehicle Details:");
		v1.displayData();
		System.out.println("On-Road Price :"+v1.getDetails());
		
		System.out.println();
		System.out.println("Any update in vehicle price :");
		String choice = sc.nextLine();
		if(choice.equalsIgnoreCase("no"))
		{
			System.exit(0);
		}
	
		System.out.print("Enter Base Price :");
		double basePrice2 = Double.parseDouble(sc.nextLine());
		
		v1.setBasePrice(basePrice2);
		v1.getBasePrice();
		System.out.println();
		System.out.println("Updated Vehicle Details:");
		v1.displayData();
		System.out.println("On-Road Price :"+v1.getDetails());
		sc.close();
	}
}

/*
 Enter Vehicle Type: Car
Enter Model Name: Swift
Enter Engine Capacity (in CC): 1200
Enter Base Price: 700000

Vehicle Details:
Type: Car
Model Name: Swift
Engine Capacity: 1200 CC
Base Price: 700000.0
On-Road Price: 826000.0

Any update in vehicle price? No
========================================

Enter Vehicle Type: Bike
Enter Model Name: Pulsar
Enter Engine Capacity (in CC): 150
Enter Base Price: 120000

Vehicle Details:
Type: Bike
Model Name: Pulsar
Engine Capacity: 150 CC
Base Price: 120000.0
On-Road Price: 134400.0

Any update in vehicle price? Yes
Enter New Base Price: 130000

Updated Vehicle Details:
Type: Bike
Model Name: Pulsar
Engine Capacity: 150 CC
Base Price: 130000.0
On-Road Price: 145600.0
 */




