package com.losse_coupling;

public class Tea implements HotDrink 
{
	@Override
	public void prepare()
	{
		System.out.println("Preparing Tea");
	}
}
