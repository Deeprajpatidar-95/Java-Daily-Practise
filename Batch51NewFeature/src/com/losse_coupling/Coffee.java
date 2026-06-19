package com.losse_coupling;

public class Coffee implements HotDrink 
{
	@Override
	public void prepare()
	{
		System.out.println("Prepareing Coffee");
	}
}
