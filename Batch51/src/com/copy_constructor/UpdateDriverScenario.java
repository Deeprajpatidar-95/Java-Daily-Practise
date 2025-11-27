package com.copy_constructor;
import java.util.Scanner;

class Driver
{
	private String name;
	private int age;
	
	Driver(String name, int age)
	{
		this.name = name;
		this.age = age;
	}
	
	public void display()
	{
		System.out.println("Name is "+name);
		System.out.println("Age is :"+age);
	}
}

class Car
{
	private String brand;
	private String model;
	private int year;
	private Driver driver;
	
	
	public Car(String brand, String model, int year, Driver driver) 
	{
		super();
		this.brand = brand;
		this.model = model;
		this.year = year;
		this.driver = driver;
	}
	public Car(Car car)
	{
		this.brand = car.brand;
		this.model = car.model;
		this.year = car.year;
		this.driver = car.driver;
	}
	
	public void changeDriver(Driver newDriver)
	{
		driver = newDriver;
	}
	
	public void dispay()
	{
		System.out.println("Brand :"+brand);
		System.out.println("Model :"+model);
		System.out.println("Year :"+year);
	}
}

public class UpdateDriverScenario 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter choice :");
		int choice = Integer.parseInt(sc.nextLine());
		
		switch(choice)
		{
		 case 1:
		 {
			 System.out.print("Enter brand name :");
			 String brand = sc.nextLine();
			 
			 System.out.print("Enter Model name :");
			 String model = sc.nextLine();
			 
			 System.out.print("Enter year :");
			 int year = Integer.parseInt(sc.nextLine());
			 
			 System.out.print("Enter Drive name :");
			 String name = sc.nextLine();
			 
			 System.out.print("Enter Driver age :");
			 int age = Integer.parseInt(sc.nextLine());
			 
			 System.out.print("Enter Second Drive name :");
			 String name1 = sc.nextLine();
			 
			 System.out.print("Enter Second Driver age :");
			 int age1 = Integer.parseInt(sc.nextLine());
			 
			 Driver d = new Driver(name, age);
			 Car c = new Car(brand, model, year, d);
			 
			 System.out.println("");		
			 System.out.println("First Driver");
			 c.dispay();
			 d.display();
			 	 
			 d = new Driver(name1, age1);
			 Car c1 = new Car(c);
			 c.changeDriver(d);
			 System.out.println("");		
			 System.out.println("After change");
			 c1.dispay();
			 d.display();
			 break;
		 }
		 case 2:
		 {
			 System.out.print("Enter brand name :");
			 String brand = sc.nextLine();
			 
			 System.out.print("Enter Model name :");
			 String model = sc.nextLine();
			 
			 System.out.print("Enter year :");
			 int year = Integer.parseInt(sc.nextLine());
			 
			 System.out.print("Enter Drive name :");
			 String name = sc.nextLine();
			 
			 System.out.print("Enter Driver age :");
			 int age = Integer.parseInt(sc.nextLine());
			 
			 Driver d = new Driver(name, age);
			 Car c = new Car(brand, model, year, d);
			 
			 System.out.println();
			 System.out.println("Car 1:");
			 c.dispay();
			 d.display();
			 
			 Car c1 = new Car(c);
			 System.out.println();
			 System.out.println("Car 2:");
			 c1.dispay();
			 d.display();
			 break;
		 }
		 default : System.err.println("Invalid case");
		}
		sc.close();
	}

}


/*
 * 
Change the Driver scenario.

Scenario Description :-
------------------------
This is a scenario based program on Copy Constructor and Deep copy concept (another object) with HAS-A realtion. 

It describes that if we create another object by using copy constructor and deep copy concept then Modification done in first object will not reflect another object that means another object will remain unchanged.

Coding Requirements :
=====================
Create a BLC class called Driver with the following private non static fields:

-> name;
-> age;

Constructor :-
--------------
Implement a parameterized constructor to initialize all non static fields.
Implement getter and setter methods for all non static fields.


Create a BLC class Car with the following attributes:
-> private String brand;
-> private String model;
-> private int year;
-> private Driver driver;

Constructor :-
--------------
Implement a parameterized constructor to initialize all non static fields.

Implement a copy constructor (which accepts Car as a paraneter) for the Car  and initializes the new Car object with the existing object properties. [Deep copy]

methods()
----------
Implement getter and setter methods for all non static fields.

Implement a method named changeDriver(Driver newDriver) to update the driver of the car with public modifier and void as a return type.


Create an ELC class UpdateDriverScenario with main method.

Create two Car objects by using Deep copy concept.
Now, Change the Driver from first Car object by using changeDriver() method.
Verify drived changed in both the Car Objects OR only 1 object. [Deep Copy] 

Output :
=== Before Changing Driver ===
Original Car: Car Brand: Hyundai, Model: Creta, Year: 2025, Driver Name: Scott, Age: 30
Copied   Car: Car Brand: Hyundai, Model: Creta, Year: 2025, Driver Name: Scott, Age: 30

=== After Changing Driver ===
Original Car: Car Brand: Hyundai, Model: Creta, Year: 2025, Driver Name: Alen, Age: 35
Copied   Car: Car Brand: Hyundai, Model: Creta, Year: 2025, Driver Name: Scott, Age: 30

 */


























