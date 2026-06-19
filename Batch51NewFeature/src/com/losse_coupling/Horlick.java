package com.losse_coupling;

public class Horlick implements HotDrink
{
	@Override
	public void prepare()
	{
		System.out.println("Prepare horlick");
	}
}
