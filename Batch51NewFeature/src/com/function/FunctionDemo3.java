package com.function;

import java.util.function.Function;

record Employee(Integer id, String name, Double salary)
{
}

public class FunctionDemo3 
{
	public static void main(String[] args) 
	{
		Employee e1 = new Employee(101, "Deep", 99000D);
		Function<Employee, String> fn3 = emp -> emp.name();
		
		IO.println("Name of the Employee is :"+fn3.apply(e1));
		
		Function<Employee, Double> fn4 = emp -> emp.salary();
		
		IO.println("Employee salary is : "+fn4.apply(e1));
	}
}
