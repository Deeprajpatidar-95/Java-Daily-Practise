package com.type_parameter;

class Accept<T>
{
	private T data;
	
	public Accept(T data)
	{
		super();
		this.data = data;
	}
	
	public T getData()
	{
		return this.data;
	}
}

public class TypeParameterDemo 
{
	public static void main(String[] args) 
	{
		Accept<Integer> intType = new Accept<Integer> (12);
		IO.println("Integer type is :"+intType.getData());
		
		Accept<Double> doubleType = new Accept<Double>(12.90);
		IO.println("Double type is :"+doubleType.getData());
		
		Accept<Character> charType = new Accept<Character>('A');
		IO.println("Character type is :"+charType.getData());
		
		Accept<Student> studType = new Accept<Student>(new Student(111, "Deep"));
		IO.println("Student type is :"+studType.getData());
	}
}

class Student
{
	private int id;
	private String name;
	
	public Student(int id, String name)
	{
		super();
		this.id = id;
		this.name = name;
	}
	
	public String toString()
	{
		return "Student [id = "+ id +", name = "+ name +"]";
	}
}






