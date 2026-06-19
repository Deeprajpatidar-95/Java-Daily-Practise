package com.equals;

class Student1
{
	private int rollno;
	private String name;
	private String course;
	
	
	public Student1(int rollno, String name, String course) 
	{
		super();
		this.rollno = rollno;
		this.name = name;
		this.course = course;
	}
	
	 @Override
	public int hashCode()
	{
		return this.rollno;
	}
	
	 @Override
	 public boolean equals(Object obj)
	 {
		 int roll1 = this.rollno;
		 String nam1 = this.name;
		 String cou1 = this.course;
		 
		 Student1 stu2 = (Student1) obj;
		 int roll2 = stu2.rollno;
		 String nam2 = stu2.name;
		 String cou2 = stu2.course;
		 
		 if(roll1==roll2 && nam1.equals(nam2) && cou1.equals(cou2))
		 {
			 return true;
		 }
		 else
		 {
			 return false;
		 }
	 }
	
}

public class PractiseEqualsMethod 
{
	public static void main(String[] args) 
	{
		Student1 stu1 = new Student1(101, "Deep", "Java");
		Student1 stu2 = new Student1(101, "Deep", "Java");
		
		IO.println(stu1==stu2);
		IO.println(stu1.equals(stu2));
		IO.println(stu1.hashCode());
		IO.println(stu2.hashCode());
	}
}
