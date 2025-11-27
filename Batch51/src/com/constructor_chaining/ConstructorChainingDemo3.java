package com.constructor_chaining;

class Super
{
	public Super(String str)
	{
		super();
		System.out.println("Institute name is :"+str);
	}
}

class Sub extends Super
{
	public Sub(String name)
	{
		super(name);
	}
}

public class ConstructorChainingDemo3
{
	public static void main(String[] args) 
	{
		//Sub s1 = new Sub("NIT");
	}
}

//===================================================================================================================

//class Super
//{
//	public Super(String str)
//	{
//		System.out.println(str);
//	}
//}
//
//class Sub extends Super
//{
//	Sub()
//	{
//		super(getValue()); //error
//	}
//	
//	public  String getValue()
//	{
//		return "Hello";
//	}
//}
//
//public class ConstructorChainingDemo3
//{
//	public static void main(String[] args) 
//	{
//		//Sub sub = new Sub();
//	}
//}





