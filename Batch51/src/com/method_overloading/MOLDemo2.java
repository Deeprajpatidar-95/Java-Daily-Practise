package com.method_overloading;

record Student(int roll, String name)
{
	
}
record Employee(int id, double salary)
{
	
}

class Sample
{
	public static void accept(Student stu)
	{
		System.out.println("Roll Number is :"+stu.roll());
		System.out.println("Student name is :"+stu.name());
	}
	
	public static void accept(Employee emp)
	{
		System.out.println("Employee id is :"+emp.id());
		System.out.println("Salary is :"+emp.salary());
	}
}

public class MOLDemo2 
{
	public static void main(String[] args) 
	{
		Sample.accept(new Employee(101, 50000));
		Sample.accept(new Student(1, "Deepraj"));
	}
}
