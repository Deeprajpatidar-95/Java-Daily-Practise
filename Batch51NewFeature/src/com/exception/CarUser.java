package com.exception;

class CarStoppedException extends Exception
{
	private static final long serialVersionUID = 1L;

	public CarStoppedException(String msg)
	{
		super(msg);
	}
}

class CarPunctureException extends Exception
{
	private static final long serialVersionUID = 1L;
	
	public CarPunctureException(String msg)
	{
		super(msg);
	}
}

class CarHeatException extends Exception
{
	private static final long serialVersionUID = 1L;
	public CarHeatException(String msg)
	{
		super(msg);
	}
}

class CarTest
{
	public static void Stop(String msg) throws CarStoppedException
	{
		if(msg.equalsIgnoreCase("stop"))
		{
			throw new CarStoppedException("Car Stoped for some reason");
		}
		else
		{
			IO.println("Car is Running");
		}
	}
	
	public static void puncture(String msg) throws CarPunctureException
	{
		if(msg.equalsIgnoreCase("puncture"))
		{
			throw new CarPunctureException("Car is punctured ");
		}
		else
		{
			IO.println("Car is Running");
		}
	}
	
	public static void carHeat(int temp) throws CarHeatException
	{
		if(temp>50)
		{
	    	throw new CarHeatException("Car is heated more the 50 degrees");
		}
		else
		{
			IO.println("Car Temperature is normally");
		}
	}
}

public class CarUser 
{
	void main()
	{
		String stop = IO.readln("Enter a String values : ").toLowerCase();
		String pun = IO.readln("Enter a String 2  values : ").toLowerCase();
		int heat = Integer.parseInt(IO.readln("Enter Heat values : "));
		try
		{
			CarTest.Stop(stop);
			CarTest.puncture(pun);
			CarTest.carHeat(heat);
		}
		catch(CarStoppedException e)
		{
			System.err.println(e.getMessage());
		}
		catch(CarPunctureException e)
		{
			System.err.println(e.getMessage());
		}
		catch(CarHeatException e)
		{
			System.err.println(e.getMessage());
		}
		
	}
}

/*
 * Implement a Java program that simulates various car-related exceptions using custom exception classes (CarStopped, CarPuncture, CarHeat). 
The program should handle different scenarios and test cases using the CarTest class and demonstrate exception handling through static methods.

-> Create CarStoppedException class : extends Exception
   Purpose: This class is used for raise the exception if car is stops for reasons other than puncture or overheating.

-> Constructor:
   Parameterized Constructor with String as parameter

---------------------------------------

-> Create CarPunctureException class: extends Exception
   This class is used for raise the exception if car is punctured.

-> Constructor:
   Parameterized Constructor with String as parameter

---------------------------------------

-> Create CarHeatException class: extends Exception
   This class is used for raise the exception if the car engine is more than 50 degrees Celsius

-> Constructor:
   Parameterized Constructor with String as parameter

---------------------------------------

-> Create CarTest class:
   Contains static methods to simulate car operations and throw exceptions based on certain conditions.

-> Instance Variables:
   No Instance Variables

-> Methods:
   Stop(String): void: static
   This class throws CarStoppedException. If the string is  stop  throw new exception and get the message or else message is Car not stall


-> Methods:
   puncture(String): void: static: public
   This class throws CarPunctureException. If the string is puncture  throw new exception and get the message line  Car is punctured  or else message is Car not stall.

-> Methods:
   carHeat(int): void: static : public
   This class throws CarHeatException. If the car heat is more than 50 degrees calicoes it throw new exception and get the message line  Car is heated more the 50 degrees  or else message is Car not stall.

---------------------------------------

-> Create ELC class CarUser :-
   Invoke stop, puncture, and carHeat methods with appropriate messages or temperatures to test different scenarios.
   Ensure that exceptions are properly thrown and caught where applicable.


Test Cases for Car Exceptions
----------------------------------

Car Stopped Exception Test:
Action: Invoke CarTest.stop("stop").
Expected Output: Should throw CarStoppedException with message "Car stopped for some reason."

Car Not Started Test:
Action: Invoke CarTest.stop("go").
Expected Output: Should print "Car not stalled."

Car Puncture Exception Test:
Action: Invoke CarTest.puncture("puncture").
Expected Output: Should throw CarPunctureException with message "Car is punctured."

Car Not Punctured Test:
Action: Invoke CarTest.puncture("move").
Expected Output: Should print "Car not punctured."

Car Overheating Exception Test:
Action: Invoke CarTest.carHeat(60).
Expected Output: Should throw CarHeatException with message "Car is heated more than 50 degrees Celsius."

Car Temperature Normal Test:
Action: Invoke CarTest.carHeat(40).
Expected Output: Should print "Car temperature normal."

 */



























