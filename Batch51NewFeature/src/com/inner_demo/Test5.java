package com.inner_demo;

class Car
{
	private String make;
	private String model;
	private Engine engine;
	
	public Car(String make, String model, int horsePower)
	{
		this.make = make;
		this.model = model;
		this.engine = new Engine(horsePower);
	}
	
	//Inner class
	private class Engine
	{
		private int horsePower;
		
		public Engine(int horsePower)
		{
			this.horsePower = horsePower;
		}
		
		public void start()
		{
			IO.println("Engine Started! HorsePower :"+horsePower);
		}
		
		public void stop()
		{
			IO.println("Engine Stoped.");
		}
	} //Inner class closed
	
	public void startCar()
	{
		IO.println("Starting "+make+" "+model+" ");
		this.engine.start();
	}
	
	public void stopCar()
	{
		IO.println("Stopping "+make+" "+model+" ");
		this.engine.stop();
	}
} //Outer class closed

public class Test5 
{
	public static void main(String[] args) 
	{
		Car myCar = new Car("Naxon", "EV", 1200);
		
		myCar.startCar();
		myCar.stopCar();
	}
}































