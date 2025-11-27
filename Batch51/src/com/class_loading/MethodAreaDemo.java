package com.class_loading;

class Employee
{
}
class Student
{
}
class Customer
{
}
public class MethodAreaDemo
{
	public static void main(String[] args) 
	{
		Class cls = Employee.class;
		System.out.println("Fully Qualified name is :"+cls.getName());
		
		cls = Student.class;
		System.out.println("Fully Qualified name is :"+cls.getName());
		
		cls = Customer.class;
		System.out.println("Fully Qualified name is :"+cls.getName());
	}
}
