package com.exception;

public class MultipleCatchDemo3 
{
	void main()
	{
		try
		{
			String str1 = "Java";
			IO.println(str1.toUpperCase());
			
			String str2 = "Ravi";
			int x = Integer.parseInt(str2);
			IO.println("Number is : "+x);
		}
		catch(NumberFormatException | NullPointerException e)
		{
			if(e instanceof NumberFormatException)
			{
				IO.println("Number is not in a proper format...");
			}
			else if(e instanceof NullPointerException)
			{
				IO.println("Reference is pointing to null...");
			}
		}
		IO.println("Main method ended..");
	}
}
