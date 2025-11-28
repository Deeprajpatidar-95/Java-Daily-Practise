package com.method_overriding;

class Shape
{
	public void draw()
	{
		System.out.println("Generic draw!!!");
	}
}

class Sqaure extends Shape
{
	@Override
	public void draw()
	{
		System.out.println("Sqaure draw!!!!");
	}
}
public class OverridingDemo4 
{
	public static void main(String[] args) 
	{
		Shape shape = new Sqaure();
		shape.draw();
	}
}
