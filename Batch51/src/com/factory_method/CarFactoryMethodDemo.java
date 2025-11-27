
package com.factory_method;

import java.util.Scanner;

public class CarFactoryMethodDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		while(true)
		{
			
			System.out.print("Enter Car Model : ");
			String carModel = sc.nextLine();
			
			System.out.print("Enter car Year :");
			int carYear = Integer.parseInt(sc.nextLine());
			
			System.out.print("Enter Base Premium :");
			double basePremium = Double.parseDouble(sc.nextLine());
			
			System.out.print("Enter Driver Age :");
			int driverAge = Integer.parseInt(sc.nextLine());
			
			CarFactoryMethod c1 = CarFactoryMethod.getCarObject(carModel, carYear, basePremium, driverAge);
			
			System.out.println();
			c1.displayData();
			
			System.out.println();
			System.out.println("Calculated Insurance Premium :"+c1.calculatePrimium(basePremium));
			
			System.out.println();
			System.out.print("Do you want to again [yes/no]");
			String choice = sc.nextLine();
			
			if(choice.equalsIgnoreCase("no"))
			{
				break;
			}
		}
		sc.close();
	}
}
