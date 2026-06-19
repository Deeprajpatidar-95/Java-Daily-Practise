package com.polymorphic_behavior;

class Animal
{
	public void sleep()
	{
		System.out.println("Generic Animal is sleeping");
	}
}
class Dog extends Animal
{
	public void sleep()
	{
		System.out.println("Dog Animal is Sleeping");
	}
}
class Lion extends Animal
{
	public void sleep()
	{
		System.out.println("Lion animal is sleeping");
	}
}

public class PolymorphicBehaviorDemo1 
{
	public static void main(String[] args) 
	{
		Animal a1 = new Dog();
		extecuteAnimal(a1);
		
		System.out.println("-------------------------");
		
		a1 = new Lion();
		extecuteAnimal(a1);
	}
	
	public static void extecuteAnimal(Animal animal)
	{
		animal.sleep();
	}
}
