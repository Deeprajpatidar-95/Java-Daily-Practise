package com.finally_block;

public class FinallyDemo1 
{
	void main()
	{
		IO.println("Main method Started...");
		
		try
		{
			IO.println(10/0);
			System.exit(0);
		}
		finally
		{
			IO.println("Its Finally block, Guranteed for execution...");
		}
		IO.println("Main method ended...");
	}
}
