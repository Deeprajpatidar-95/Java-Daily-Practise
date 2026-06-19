package com.static_method_interface;

@FunctionalInterface
 interface Drawable
{
	void draw();
}

public class FunctionalInterfaceDemo1
{
	public static void main(String[] args) 
	{
		Drawable d1 = new Drawable() 
		{
			
			@Override
			public void draw() 
			{
				IO.println("Draw method is overridden");
				
			}
		};
		d1.draw();
	}
}
