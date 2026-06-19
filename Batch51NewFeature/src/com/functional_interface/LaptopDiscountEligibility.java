package com.functional_interface;

import java.util.function.Predicate;

record Laptop(String brand, Double price, Integer ram, Boolean studentVerified)
{
	
}

public class LaptopDiscountEligibility 
{
	public static void main(String[] args) 
	{
		String brand = IO.readln("Enter the brand name of the Laptop : ");
		double price = Double.parseDouble(IO.readln("Enter the price of the Laptop : "));
		int ram = Integer.parseInt(IO.readln("Enter RAM in GB : "));
		boolean verify = Boolean.parseBoolean(IO.readln("Are you a verified student (true/false) : "));
		
		Laptop laptop = new Laptop(brand, price, ram, verify);
		
		Predicate<Laptop> isEligible = (lap) ->
		{
			if(lap.price()<=100000 && lap.ram()>=8 && lap.studentVerified()==true)
			{
				return true;
			}
			else
			{
				return false;
			}
		};
		
		if(isEligible.test(laptop))
		{
			IO.println(brand+" is eligible for Student Discount");
		}
		else
		{
			IO.println(brand+" is Not eligible for Student Discount");
		}
	}
}

/*
 * Develop a scenario-based program using Functional Interface to check whether a Laptop is eligible for student discount.
Create one record called Laptop.
Components :

brand : String

price : Double

ram : Integer (in GB)

studentVerified : Boolean

ELC Class :

Create an ELC class LaptopDiscountEligibility with main() method.

Use IO class to take input

Create object of Laptop

Write a Predicate<Laptop> to verify whether a laptop is eligible for student discount using the following criteria:

Eligibility Criteria:

a) Laptop price must be less than or equal to 1,00,000
b) RAM must be >= 8 GB
c) Student must be verified (studentVerified == true)

➡️ Use Logical AND (&&) operator to combine conditions.

🧪 Test Cases
Test Case 1 :
Enter the brand name of the Laptop: Dell Inspiron
Enter the price of the Laptop: 95000
Enter RAM in GB: 8
Are you a verified student (true/false): true
Dell Inspiron is eligible for Student Discount

Test Case 2 :
Enter the brand name of the Laptop: HP Omen
Enter the price of the Laptop: 120000
Enter RAM in GB: 16
Are you a verified student (true/false): true
HP Omen is not eligible for Student Discount

Test Case 3 :
Enter the brand name of the Laptop: Lenovo IdeaPad
Enter the price of the Laptop: 85000
Enter RAM in GB: 4
Are you a verified student (true/false): true
Lenovo IdeaPad is not eligible for Student Discount

Test Case 4 :
Enter the brand name of the Laptop: Acer Aspire
Enter the price of the Laptop: 90000
Enter RAM in GB: 8
Are you a verified student (true/false): false
Acer Aspire is not eligible for Student Discount
 */



































