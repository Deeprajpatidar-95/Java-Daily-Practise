package com.shallow_copy;

public class CarShallowCopy 
{
	private String CarBrand;
	private double CarPrice;
	
	public CarShallowCopy(String CarBrand, double CarPrice)
	{
		this.CarBrand = CarBrand;
		this.CarPrice = CarPrice;
	}
	
	public void setBrand(String CarBrand)
	{
		this.CarBrand = CarBrand;
	}
	
	public String getBrand()
	{
		return CarBrand;
	}
	
	public void setPrice(double CarPrice)
	{
		this.CarPrice = CarPrice;
	}
	
	public double getPrice()
	{
		return CarPrice;
	}
	
	public String getCarCategory() 
	{
        if (CarPrice >= 1000000)
        {
            return "Luxury Car";
        }
        else if (CarPrice >= 500000)
        {
            return "Mid-Range Car";
        }
        else
        {
            return "Budget Car";
        }
    }
	
	
	
	public void displayData()
	{
		System.out.println();
		System.out.println("Car Brand 1 :"+CarBrand);
		System.out.println("Car price 1:"+CarPrice);
	}
}
