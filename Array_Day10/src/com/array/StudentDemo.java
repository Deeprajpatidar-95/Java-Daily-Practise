package com.array;

import java.util.Scanner;

class Student 
{
	private int id;
	private String name;
	private double marks;
	
	public Student (int id, String name, double marks)
	{
		this.id = id;
		this.name  = name;
		this.marks = marks;
	}

	@Override
	public String toString() 
	{
		return "Student [id=" + id + ", name=" + name + ", marks=" + marks + "]";
	}
	
	
}


public class StudentDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter size of the Array :");
		int n = Integer.parseInt(sc.nextLine());
		
		Student stu[] = new Student[n];
		
		for(int i=0; i<stu.length; i++)
		{
			System.out.print("Enter student ID :");
			int id = Integer.parseInt(sc.nextLine());
			
			System.out.print("Enter student Name :");
			String name= sc.nextLine();
			
			System.out.print("Enter student Marks :");
			double marks = Double.parseDouble(sc.nextLine());
			
			System.out.println();
			stu[i] = new Student(id, name, marks);
		}
		
		for(Student student : stu)
		{
			System.out.println();
			System.out.println(student);
		}
		sc.close();
	}
}



/*
 * ---------------
Develop an array for Custom class object.

Coding requirement :
--------------------
Create a BLC class called Student.

Attributes/Properties/Fields [tightly encapsulated]

id, name and marks

Take a parameetrized constructor to initialize all the fields.

Generate toString() method.

Take an ELC class called StudentArrayDemo with main method.

Create Student array with size 3 manually.

Assign Student objects to array elements using index manually.

Take a forEach() loop to retrieve and pring array data.

Sample Output :
----------------
Student [id=101, name=Ravi, marks=89.5]
Student [id=102, name=Anita, marks=92.0]
Student [id=103, name=Kiran, marks=85.75]
*/
