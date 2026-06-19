package com.exception;

public class MultipleCatchDemo2 
{
	void main()
	{
		try
		{
			raiseException();
		}
		catch(NullPointerException e)
		{
			IO.println("Refrence is pointing to null...");
		}
		catch(NumberFormatException e)
		{
			IO.println("Number is not in a proper format..");
		}
		catch(Exception e)
		{
			IO.println("General Problem...");
		}
	}
	
	void raiseException()
	{
		String s1 = "null";
		IO.println(s1.length());
		
		String s2 = "NIT";
		int no = Integer.parseInt(s2);
		IO.println(no);
	}
}
