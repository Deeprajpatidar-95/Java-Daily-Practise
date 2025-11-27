package com.composition;
//CompositionDemo1

public class Processor 
{
	private int processor;
	private String name;
	
	public Processor(int processor, String name)
	{
		this.name = name;
		this.processor = processor;
	}

//	@Override
//	public String toString() 
//	{
//		return "Processor [processor=" + processor + ", name=" + name + "]";
//	}
	
	public void display()
	{
		System.out.println("Processor name is :"+processor);
		System.out.println("Processor name is :"+name);
	}
	
}
