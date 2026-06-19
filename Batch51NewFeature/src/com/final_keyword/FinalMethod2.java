package com.final_keyword;

class Alpha
{
	private final void accept()
	{
		IO.println("Alpha class Accept method....");
	}
}

class Beta extends Alpha
{
	public void accept()
	{
		IO.println("Beta class Accept method...");
	}
}
public class FinalMethod2 
{
	public static void main(String[] args) 
	{
		new Beta().accept();
	}
}


//Note : private method are not available to the sub class so the program will compile and execute...