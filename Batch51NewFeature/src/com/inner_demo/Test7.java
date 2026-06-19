package com.inner_demo;

class Person
{
	private String name;
	private int age;
	private Heart heart;
	
	public Person(String name, int age)
	{
		this.name = name;
		this.age = age;
		this.heart = new Heart();
	}
	
	public void describle()
	{
		IO.println("Name :"+name);
		IO.println("Age :"+age);
		IO.println("Heart beats per minutes :"+this.heart.getBeatsPerMinute());
	}
	
	//Inner class Representing the Heart
	private class Heart
	{
		private int beatsPerMinute;
		
		public Heart()
		{
			this.beatsPerMinute = 72;
		}

		public int getBeatsPerMinute() 
		{
			return this.beatsPerMinute;
		}

		public void setBeatsPerMinute(int beatsPerMinute) 
		{
			this.beatsPerMinute = beatsPerMinute;
		}
	}
}

public class Test7 
{
	public static void main(String[] args) 
	{
		Person person  = new Person("Deepraj", 22);
		person.describle();
	}
}















