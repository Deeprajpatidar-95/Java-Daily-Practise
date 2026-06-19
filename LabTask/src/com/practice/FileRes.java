package com.practice;

public class FileRes implements AutoCloseable
{

	public void close() throws Exception
	{
		System.out.println("Close File Resources.....");
	}
	
}
