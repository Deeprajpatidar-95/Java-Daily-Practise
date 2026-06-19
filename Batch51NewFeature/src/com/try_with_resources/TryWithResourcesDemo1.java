package com.try_with_resources;

import java.io.Closeable;

class FileResource implements Closeable
{
	public void close()
	{
		IO.println("File Resource closed!!!");
	}
}

class DatabaseResource implements AutoCloseable
{
	public void close()
	{
		IO.println("Database Resource closed!!!!");
	}
}


public class TryWithResourcesDemo1 
{
	void main() throws Exception
	{
		FileResource fr = new FileResource();
		DatabaseResource dr = new DatabaseResource();
		
		try(fr;dr)
		{
			IO.println(10/0);
		}
	}
}

