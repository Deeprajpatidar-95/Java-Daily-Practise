package com.java_8_features;

public interface Vehicle 
{
	void run();
	void horn();
	
	default void digitalMeter()
	{
		IO.println("Digital meter facility coming soon...");
	}
}
