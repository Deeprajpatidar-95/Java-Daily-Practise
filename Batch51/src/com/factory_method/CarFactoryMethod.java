package com.factory_method;

public class CarFactoryMethod 
{
	private String carModel;
	private int carYear;
	private double basePremium;
	private int driverAge;
	
	private CarFactoryMethod(String carModel, int carYear, double basePremium, int driverAge)
	{
		if(carYear<=0 || basePremium<=0 || driverAge<=0)
		{
		System.err.println("Invalid Data");
		System.exit(0);
		}
		this.carModel = carModel;
		this.carYear = carYear;
		this.basePremium = basePremium;
		this.driverAge = driverAge;
	}
	
	public static CarFactoryMethod getCarObject(String carModel, int carYear, double basePremium, int driverAge)
	{
		return new CarFactoryMethod(carModel, carYear, basePremium, driverAge);
	}
	
	public double calculatePrimium(double basePremium)
	{
		if(driverAge<25)
		{
			return basePremium+(basePremium*20/100);
		}
		else if(driverAge>=25 && driverAge<=40)
		{
			return basePremium+(basePremium*10/100);
		}
		else 
		{
			return basePremium+(basePremium*5/100);
		}
	}
	
	public void displayData()
	{
		System.out.println("Car Details :");
		System.out.println("Car Model :"+carModel);
		System.out.println("Car Year :"+carYear);
		System.out.println("Base Premium :"+basePremium);
		System.out.println("Driver Age :"+driverAge);
	}
}
