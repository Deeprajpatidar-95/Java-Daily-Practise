package com.method_hideing;

class Bird
{
	protected static double height = 2.2;
	public static void fly() 
	{
		IO.println("Generic bird is flying");
	}
}

class Parrot extends Bird
{
	protected static double height = 1.2;
	//@Override
	public static void fly() //Method hiding
	{
		IO.println("Parrot Bird is flying");
	}
}
class Sparrow extends Bird
{
	protected static double height = 1.2;
	public static void fly()  //Method hiding
	{
		IO.println("Sparrow Bird is flying");
	}
}

public class MethodHideingDemo5 
{
	public static void main(String[] args) 
	{
		Bird bird = new Parrot();
		IO.println("Heigth is :"+bird.height);
		//bird.fly();
	}
}




