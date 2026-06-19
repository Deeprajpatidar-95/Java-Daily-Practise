package com.method_overriding;

class Vehicle
{
	public int tankCapacity()
	{
		return 80;
	}
	public void printTankCapacity()
	{
		System.out.println(this.tankCapacity());
	}
}
class Car extends Vehicle
{
	public int tankCapacity()
	{
		return 40;
	}
//	@Override
//	public void printTankCapacity()
//	{
//		System.out.println(super.tankCapacity());
//	}
}

public class InterviewQuestion 
{
	public static void main(String[] args) 
	{
		Vehicle vehicle = new Car();
		vehicle.printTankCapacity();
	}
}
