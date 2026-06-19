package com.record;

public record EmployeeRecord(int id, String name) 
{
	public  EmployeeRecord
	{
		if(id<=0)
		{
			System.err.println("ID must be positive");
			System.exit(0);
		}
	}
}
