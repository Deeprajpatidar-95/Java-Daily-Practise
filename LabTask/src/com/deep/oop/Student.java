package com.deep.oop;
//BLC
public class Student 
{
	int rollNumer;
	String name;
	double height;
	
	public void talk()
	{
		System.out.println("Hello Learner, I am :"+name);
		System.out.println("My roll Number is :"+rollNumer);
		System.out.println("My height is :"+height);
	}
	
	public void writeExam()
	{
		System.out.println("I am "+name+" every saturday writing exam !!!");
	}
}
