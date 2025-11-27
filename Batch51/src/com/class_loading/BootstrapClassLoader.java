package com.class_loading;

class Sample
{
	
}

public class BootstrapClassLoader 
{
	public static void main(String[] args) 
	{
		System.out.println("Super class for platform class loader :");
		System.out.println(Sample.class.getClassLoader().getParent().getParent());
	}
}
