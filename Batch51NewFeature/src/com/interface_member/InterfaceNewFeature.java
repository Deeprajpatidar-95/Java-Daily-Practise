package com.interface_member;

interface Printable
{
	int SPEED = 80;  // public + static + final
	
	void print();  //public + abstract
	
	default void m1()  // public (JDK 1.0)
	{
		m3();
		m4();
	}
	
	static void m2()  // public (JDK 1.8)
	{
		IO.println("Public m2 Static method.....");
		m4();
	}
	
	private void m3()   // private non static method [Java 9V] 
	{
		IO.println("Private non static method.....");
	}
	
	private static void m4()  // private static method [Java 9V]
	{
		IO.println("Private Static method.....");
	}
}

class Print implements Printable
{
	@Override
	public String toString()
	{
		return "Java";
	}
	
	public void print()
	{
		IO.println("Printing Something.....");
	}
}

public class InterfaceNewFeature 
{
	public static void main(String[] args) 
	{
		Printable p1 = new Print();
		IO.println(p1.toString());
		p1.print();
		p1.m1();
		Printable.m2();
	}

}














