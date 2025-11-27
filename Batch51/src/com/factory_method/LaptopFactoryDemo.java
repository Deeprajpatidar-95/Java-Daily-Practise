package com.factory_method;

import java.util.Scanner;

public class LaptopFactoryDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		while (true)
		{
			System.out.print("Enter Laptop Brand :");
			String name = sc.nextLine();
			
			System.out.print("Enter Model Year :");
			int modelYear = Integer.parseInt(sc.nextLine());
			
			System.out.print("Enter Laptop Price :");
			double price = Double.parseDouble(sc.nextLine());
			
			System.out.print("Enter Custmer Age :");
			int custAge = Integer.parseInt(sc.nextLine());
			
			LaptopFactory lab = LaptopFactory.getLaptopObject(name, modelYear, price, custAge);
			lab.display();
			
			System.out.println();
			System.out.println("Calculated Insurance Premium :"+lab.calculatePremium(price));
			
			System.out.println();
			System.out.print("Do you want to contiune[yes/no] :");
			String choice = sc.nextLine();
			
			if(choice.equalsIgnoreCase("no"))
			{
				break;
			}
		}
		sc.close();
	}
}


/*
Description:

Create a class LaptopFactoryMethod that helps generate Laptop insurance premium based on:

Brand name

Model year

Base value

Customer age

The factory method should validate the data and calculate premium based on age and model year conditions.

Requirements
Fields:

private String brand;

private int modelYear;

private double baseValue;

private int customerAge;

Constructor:

Private & parameterized (initialize all fields).

If any value is invalid (like <=0), print "Invalid Data" and terminate program.

Static Factory Method:
public static LaptopFactoryMethod getLaptopObject(String brand, int modelYear, double baseValue, int customerAge)


→ returns a new object.

Method 1:
public double calculatePremium(double baseValue)


Conditions:

If modelYear < 2018 → add 15% extra.

If customerAge < 25 → add 10% extra.

Else if customerAge >= 25 && customerAge <= 40 → add 5%.

Else → add 3%.

Method 2:
public void displayData()


→ prints laptop details.

✅ Sample Output
Enter Laptop Brand : Dell
Enter Model Year : 2017
Enter Base Value : 60000
Enter Customer Age : 22

Laptop Details :
Brand : Dell
Model Year : 2017
Base Value : 60000.0
Customer Age : 22

Calculated Insurance Premium : 69000.0
*/
