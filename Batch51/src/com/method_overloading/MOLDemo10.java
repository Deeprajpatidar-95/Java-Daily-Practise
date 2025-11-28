package com.method_overloading;

class Test6
{
	public void accept(byte d)
	{
		System.out.println("Byte");
	}
	public void accept(short d)
	{
		System.out.println("Short");
	}
}

public class MOLDemo10 
{
	public static void main(String[] args) 
	{
		Test6 t = new Test6();
		//t.accept(9); //Error
		t.accept((byte)9); //Byte
		t.accept((short)9); //Short
	}
}
