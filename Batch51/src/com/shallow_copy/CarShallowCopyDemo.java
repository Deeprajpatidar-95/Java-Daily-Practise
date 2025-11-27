package com.shallow_copy;

import java.util.Scanner;

public class CarShallowCopyDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter car brand :");
		String CarBrand = sc.nextLine();
		
		System.out.print("Enter car price :");
		double CarPrice = Double.parseDouble(sc.nextLine());
		
		CarShallowCopy c1 = new CarShallowCopy(CarBrand, CarPrice);
//		System.out.println("Category : "+c1.getCarCategory());
		
		c1.displayData();
		System.out.println("Category : "+c1.getCarCategory());
		
		System.out.println();
		System.out.print("Enter car brand :");
		String CarB = sc.nextLine();
		
		System.out.print("Enter car price :");
		double CarP = Double.parseDouble(sc.nextLine());
		
		CarShallowCopy c2 = c1;
		c2.setBrand(CarB);
		c2.setPrice(CarP);
		System.out.println();
		
		System.out.println("After Modification :");
		c1.displayData();
		c2.displayData();
		System.out.println();
		System.out.println("Category : "+c2.getCarCategory());
		sc.close();
	}
}



/*
 Description:

Create a class Car (Business Logic Class)

Non-static Fields:

brand : private String

price : private double

Constructor:

Parameterized constructor to initialize the fields.

Methods:

Create setter and getter methods for both fields.

Create a method getCarCategory() that returns the category of the car based on the following conditions:

If price >= 1000000 → return "Luxury Car"

If price >= 500000 && price < 1000000 → return "Mid-Range Car"

Else → return "Budget Car"

Create a toString() method to display all car details.

Execution Logic Class (CarDemo):

Take input for brand and price using Scanner.

Create an object car1.

Create a shallow copy object car2 = car1;

Print details of both cars and their category.

Change the price of car2.

Print both again to show shallow copy behavior and category change.

✅ Expected Output:
Enter Car Brand : Tata
Enter Car Price : 600000

Before modifying price:
Car 1 Details : Brand = Tata, Price = 600000.0, Category = Mid-Range Car
Car 2 Details : Brand = Tata, Price = 600000.0, Category = Mid-Range Car

After modifying price of Car 2:
Car 1 Details : Brand = Tata, Price = 1200000.0, Category = Luxury Car
Car 2 Details : Brand = Tata, Price = 1200000.0, Category = Luxury Car
 
 */
