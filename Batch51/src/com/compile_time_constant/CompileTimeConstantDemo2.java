package com.compile_time_constant;

class Foo
{
	public static final int a = m1();
	
	public static int m1()
	{
		return 100;
	}
	
	static 
	{
		System.out.println("SB");
	}
}

public class CompileTimeConstantDemo2 
{

	public static void main(String[] args)
	{
		System.out.println(Foo.a);
	}

}

//a is not compile time constant because we can initialize through method