package com.objects_class_methods;

class Employee
{
	
}

public class HaseCodeDemo1 
{
	public static void main(String[] args) 
	{
		Employee e1 = new Employee();
		Employee e2 = new Employee();
		
		IO.println(e1==e2);
		IO.println(e1.equals(e2));
		IO.println(e1.hashCode());
		IO.println(e2.hashCode());
	}
}
