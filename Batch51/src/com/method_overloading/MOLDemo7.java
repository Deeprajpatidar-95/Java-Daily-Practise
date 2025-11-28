package com.method_overloading;

class Test3
{
	public void accept(short ...d)
	{
		System.out.println("Short");
	}
	public void accept(char ...d)
	{
		System.out.println("Char");
	}
}

public class MOLDemo7 
{
	public static void main(String[] args) 
	{
		//Test3 t = new Test3();
		//t.accept(); //error
	}
}

//Here we will get compilation error because there is no relation between char
// and short based on the specific type rule.