package com.predicate;

import java.util.function.Predicate;

record Student(Integer id, String name, double marks)
{
	public String toString()
	{
		return ""+id+" : "+name+" : "+marks;
	}
}

public class PredicateDemo5
{
	public static void main(String[] args) 
	{
		Predicate<Student> p1 = student -> student.marks()>=80;
		
		Student[] students = 
		{
		    new Student(101, "Deep", 90D),
		    new Student(102, "Aman", 70D),
		    new Student(103, "Chotu", 95D),
		    new Student(104, "Sujal", 92D),
		};
		
		for(Student student : students)
		{
			if(p1.test(student))
			{
				IO.println(student+" => Pass");
			}
			else
			{
				IO.println(student+" => Fail");
			}
		}
	}
}
