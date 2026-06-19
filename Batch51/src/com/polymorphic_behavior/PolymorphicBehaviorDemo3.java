package com.polymorphic_behavior;

class Animal1
{
	public void sleep()
	{
		System.out.println("Generic Animal is sleeping");
	}
}

class Dog1 extends Animal1
{
	public void sleep()
	{
		System.out.println("Dog Animal is sleeping");
	}
	public void bark()
	{
		System.out.println("Dog is barking");
	}
}
class Lion1 extends Animal1
{
	public void sleep()
	{
		System.out.println("Lion Animal is sleeping");
	}
	public void roar()
	{
		System.out.println("Lion is roaring");
	}
}

public class PolymorphicBehaviorDemo3
{
	public static void main(String[] args) 
	{
		Animal1 a1 = new Dog1();
		executeAnimal(a1);
		
		System.out.println("-------------------");
		a1 = new Lion1();
		executeAnimal(a1);
		
	}
	
	public static void executeAnimal(Animal1... animals)
	{
		for(Animal1 animal : animals)
		{
			if(animal instanceof Dog1)
			{
				Dog1 dog = (Dog1)animal;
				dog.sleep();
				dog.bark();
			}
			else if(animal instanceof Lion1 lion)
			{
				lion.sleep();
				lion.roar();
			}
			else
			{
				animal.sleep();
			}
		}
	}
}
