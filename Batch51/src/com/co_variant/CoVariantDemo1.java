package com.co_variant;

class Shape
{
	public void draw()
	{
		System.out.println("Generic draw");
	}
}
class Square extends Shape
{
	
//	public int draw()
//	{
//		System.out.println("Square Draw");
//		return 0;
//	}
}

public class CoVariantDemo1 
{
	 public static void main(String[] args) 
	 {
		 Shape shape = new Square();
		 shape.draw();
	 }
}
