package com.polymorphic_behavior;

class Animals
{
	public void sleep()
	{
		System.out.println("Generic animal is sleeping");
	}
}
class Dogs extends Animals
{
	public void sleep()
	{
		System.out.println("Dog animal is sleeping");
	}
	
	public void bark()
	{
		System.out.println("Dog is barking");
	}
}

class Lions extends Animals
{
	public void sleep()
	{
		System.out.println("Lion is sleeping");
	}
	public void roar()
	{
		System.out.println("Lion is roaring");
	}
}

public class PolymorphicBehaviorDemo2 
{
	public static void main(String[] args) 
	{
		Animals a1 = new Dogs();
		executeAnimal(a1);
		
	}
	
	public static void executeAnimal(Animals animal)
	{
		Dogs dog = (Dogs) animal;
		dog.sleep();
		dog.bark();
	}
}
