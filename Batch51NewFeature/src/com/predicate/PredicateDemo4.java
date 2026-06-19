package com.predicate;

import java.util.function.Predicate;

record Student1(Integer id, String name, double marks)
{
	public String toString()
	{
		return ""+id+" : "+name+" : "+marks;
	}
}

public class PredicateDemo4 
{
	public static void main(String[] args) 
	{
		Predicate<Student1> p1 = student -> student.marks()>=80;
		
		Student1 s1 = new Student1(123, "Deepraj", 90D);
		if(p1.test(s1))
		{
			IO.println(s1+" => Pass");
		}
		else
		{
			IO.println(s1+" => Fail");
		}
	}
}
