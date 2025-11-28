package com.method_overloading;

class Test4
{
	public void accept(short ...d)
	{
		System.out.println("Short");
	}
	public void accept(byte ...d)
	{
		System.out.println("Byte");
	}
}

public class MOLDemo8 
{
	public static void main(String[] args) 
	{
		Test4 t = new Test4();
		t.accept();
	}
}

//Here byte will be excuted because byte is the specific type.