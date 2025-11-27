package com.deep.oop;
//BLC
public class Dog 
{
	int age;
	String name;
	double height;
	
	public void getDogInformation()
	{
		System.out.println("My dog name is : "+name);
		System.out.println("My dog height is : "+height);
		System.out.println("My dog age is : "+age);
	}
	
	public void bark()
	{
		System.out.println("My dog "+name+" any person come "+name+" is bark") ;
	}
}
