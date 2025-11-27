package com.non_static_block;

class Student
{
	private int x;
	
	public Student()
	{
		x = 100;
		System.out.println("x value is :"+x);
		return ;
	}
	{
		System.out.println("NSB");
	}
}

public class NonStaticBlockDemo6 
{
	public static void main(String[] args) 
	{
		Student i = new Student();
	}
}
