package com.java_8_features;

public class DefaultMethodInterface 
{
	public static void main(String[] args) 
	{
		Vehicle v = null;
		v= new Car();
		v.run();
		v.horn();
		v.digitalMeter();
		
		IO.println();
		
		v =  new Bike();
		v.run();
		v.horn();
		v.digitalMeter();
	}
}
