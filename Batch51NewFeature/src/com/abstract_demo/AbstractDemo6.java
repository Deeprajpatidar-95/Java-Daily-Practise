package com.abstract_demo;

abstract class Animal
{
	public abstract void checkup();
}
class Lion extends Animal
{
	@Override
	public void checkup()
	{
		IO.println("Lion is going for checkup..");
	}
}
class Bird extends Animal
{
	@Override
	public void checkup()
	{
		IO.println("Bird is going for checkup..");
	}
}
class Dog extends Animal
{
	@Override
	public void checkup()
	{
		IO.println("Dog is going for checkup..");
	}
}
class Monkey extends Animal
{
	@Override
	public void checkup()
	{
		IO.println("Monkey is going for checkup..");
	}
}
class Tiger extends Animal
{
	@Override
	public void checkup()
	{
		IO.println("Tiger is going for checkup..");
	}
}

public class AbstractDemo6
{
	public static void main(String[] args) 
	{
		Lion lion[] = {new Lion(), new Lion(), new Lion()};
		
		Bird birds[] = new Bird[2];
		birds[0] = new Bird();
		birds[1] = new Bird();
		
		Dog []dogs = new Dog[] {new Dog(), new Dog(), new Dog()};
		
		Monkey monkey = new Monkey();
		Tiger tiger = new Tiger();
		
		AnimalCheckupHospital(monkey, tiger);
		
		AnimalCheckupHospital(lion);
		AnimalCheckupHospital(dogs);
		AnimalCheckupHospital(birds);
		
	}
	
	public static void AnimalCheckupHospital(Animal ...animals)
	{
		for(Animal animal : animals)
		{
			animal.checkup();
		}
	}
}



