package com.abstract_demo;

abstract class Shape
{
	public abstract void draw();
}

class Square extends Shape
{
	@Override 
	public void draw()
	{
		IO.println("Square is drawing");
	}
}

class Rectangle extends Shape
{
	@Override 
	public void draw()
	{
		IO.println("Rectangle is drawing");
	}
}
public class AbstractDemo1 
{
	public static void main(String[] args) 
	{
		Shape s;
		s = new Square();
		s.draw();
		s = new Rectangle();
		s.draw();
	}
}




