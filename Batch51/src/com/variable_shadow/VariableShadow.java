package com.variable_shadow;

class Student
{
	private int roll = 101;
	private String name = "Deep";
	public static String course = "JAVA";

public void accept(int roll)
{
//	String name = "Scoot";
//	String course = "HTML";
	
	System.out.println("Roll number is :"+this.roll);
	System.out.println("Name is :"+this.name);
	System.out.println("Course is :"+Student.course);
}
}

public class VariableShadow 
{
	public static void main(String[] args) 
	{
		Student s1 = new Student();
		s1.accept(100);
	}
}

/*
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

 */







