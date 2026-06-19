package com.nested_class;

class BigOuter
{
	static class Nest // static nested inner class
	{
		void go()
		{
			IO.println("Hello welcome to static nested class....");
		}
	}
}

public class Test1 
{
	public static void main(String[] args) 
	{
		BigOuter.Nest n = new BigOuter.Nest();
		n.go();
	}
}
