package com.abstract_demo;
//Interview Question
 abstract class Car
 {
	 protected int speed = 90;
	 public Car()
	 {
		 IO.println("Car class Constructor");
	 }
	 public void getCarDetails()
	 {
		 IO.println("It has 4 wheels");
	 }
	 static
	 {
		 IO.println("Block");
	 }
	 
	 public abstract void run();
 }
 class Honda extends Car
 {
	 
	 @Override
	 public void run()
	 {
		 IO.println("Honda car is running");
	 }
 }

public class AbstractDemo2 
{
	public static void main(String[] args) 
	{
		Car car = new Honda();
		IO.println("Car speed is :"+car.speed);
		car.getCarDetails();
		car.run();
	}
}



