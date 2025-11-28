package com.method_overriding;

class Bird
{
	public void sleep()
	{
		System.out.println("Generic brid is sleeping!!!");
	}
}
class Hen extends Bird
{
	public void sleep()
	{
		System.out.println("Hen bird is sleeping!!!!");
	}
}
class Chick extends Hen
{
	@Override
	public void sleep()
	{
		System.out.println("Chick brid is sleeping!!!");
	}
}

public class OverridingDemo3 
{
	public static void main(String[] args) 
	{
		Bird bird = new Chick();
		bird.sleep();
	}
}
