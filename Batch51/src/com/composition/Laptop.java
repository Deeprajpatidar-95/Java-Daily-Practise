package com.composition;
//CompositionDemo1

public class Laptop 
{
	private String lpname;
	private int modelName;
	private double lpprice;
	private Processor processor;
	
	public Laptop(String lpname, int modelName, double lpprice)
	{
		this.lpname = lpname;
		this.modelName = modelName;
		this.lpprice = lpprice;
		this.processor = new Processor(7650, "intel i7");
	}
	
	public void display()
	{
		System.out.println("Leptop Name is :"+lpname);
		System.out.println("Leptop Model Name :"+modelName);
		System.out.println("Leptop Price is :"+lpprice);
		processor.display();
	}
}
