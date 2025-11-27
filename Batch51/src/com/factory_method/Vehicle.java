package com.factory_method;

public class Vehicle 
{
	private String modelName;
	private String VehicleType;
	private int engineCapacity;
	private double basePrice;
	
	public Vehicle(String modelName, int engineCapacity, double basePrice, String VehicleType)
	{
		this.modelName = modelName;
		this.engineCapacity = engineCapacity;
		this.basePrice = basePrice;
		this.VehicleType = VehicleType;
	}
	
	public void setBasePrice(double basePrice)
	{
		this.basePrice = basePrice;
	}
	
	public double getBasePrice()
	{
		return basePrice;
	}
	
	public static Vehicle getVehicleObject(String modelName, int engineCapacity, double basePrice, String VehicleType)
	{
		return new Vehicle(modelName, engineCapacity, basePrice, VehicleType);
	}
	
	public double getDetails()
	{
		if(VehicleType.equalsIgnoreCase("car"))
		{
			return basePrice+(basePrice*18/100);
		}
		else if(VehicleType.equalsIgnoreCase("bike"))
		{
			return basePrice+(basePrice*12/100);
		}
		else if(VehicleType.equalsIgnoreCase("truck"))
		{
			return basePrice+(basePrice*25/100);
		}
		else
		{
			return basePrice;
		}
	}
	
	public void displayData()
	{
		System.out.println("Vehcile Type is :"+VehicleType);
		System.out.println("Model Name :"+modelName);
		System.out.println("Engine Capacity is :"+engineCapacity);
		System.out.println("Base Price :"+basePrice);
	}
}
