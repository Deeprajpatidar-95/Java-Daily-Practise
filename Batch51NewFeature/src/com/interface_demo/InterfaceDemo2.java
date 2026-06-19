package com.interface_demo;

sealed interface Moveable
{
	int SPEED = 100; //public + static + final
	void move(); // public abstract void move()
}

non-sealed class Car implements Moveable
{
	@Override
	public void move()
	{
//		SPEED = 120;  invalid 
		System.out.println("Car speed is :"+SPEED);
	}
}

public class InterfaceDemo2 
{
	public static void main(String[] args) 
	{
		Moveable m = new Car();
		m.move();
		
		System.out.println("Speed of the car is :"+Moveable.SPEED);
	}
}
