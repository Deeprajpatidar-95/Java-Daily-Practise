package com.losse_coupling;

public class LooseCouplingDemo1 
{
	public static void main(String[] args) 
	{
		Restaurant.acceptObject(new Tea());
		Restaurant.acceptObject(new Coffee());
		Restaurant.acceptObject(new Horlick());
	}
}
