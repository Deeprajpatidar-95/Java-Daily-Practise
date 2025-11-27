package com.copy_constructor;

public class Doll 
{
	private String dollName;
	private double height;
	
	public Doll(String dollName, double height)
	{
		this.dollName = dollName;
		this.height = height;
	}
	public Doll(Doll doll)
	{
		this.dollName = doll.dollName;
		this.height = doll.height;
	}
	
	public String toString()
	{
		return "Doll [Doll Name :"+dollName+", Doll Heigt :"+height+"]";
	}
}
