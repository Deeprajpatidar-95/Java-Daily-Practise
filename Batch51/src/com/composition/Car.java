package com.composition;

//CompositionDemo

public class Car 
{
	private String name;
	private int model;
	private Engine engine;
	
	public Car(String name, int model)
	{
		super();
		this.name = name;
		this.model = model;
		this.engine = new Engine("Petrol", 1200);
	}

	@Override
	public String toString() 
	{
		return "Car [name=" + name + ", model=" + model + ", engine=" + engine + "]";
	}
	
	
}
