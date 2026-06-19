package com.practice;

public class DatabaseRes implements AutoCloseable
{
	@Override
	public void close() throws Exception
	{
		System.out.println("Close database Resources.....");
	}
}
