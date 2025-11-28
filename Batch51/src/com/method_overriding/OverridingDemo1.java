package com.method_overriding;

class Animal
{
	public void eat()
	{
		System.out.println("Generic eating");
	}
}

class Dog extends Animal
{
	public void eat()
	{
		System.out.println("Dog is eating");
	}
}

public class OverridingDemo1 
{
	public static void main(String[] args) 
	{
		Animal a = new Dog();
		a.eat();
	}
}
