package com.inner_demo;

class University
{
	private String name;
	
	public University(String name)
	{
		this.name = name;
	}
	
	public void displayUniversityName()
	{
		IO.println("University name is :"+this.name);
	}
	
	public class Department
	{
		private String name;
		private String headOfDepartment;
		
		public Department(String name, String headOfDepartment)
		{
			this.name = name;
			this.headOfDepartment = headOfDepartment;
		}
		
		//method to display department details
		public void displayDepartmentDetails()
		{
			displayUniversityName();
			IO.println("Department name :"+name);
			IO.println("Head of Department :"+headOfDepartment);
		}
	}
}

public class Test8 
{
	public static void main(String[] args) 
	{
		University university = new University("JNTU");
		University.Department cs = university.new Department("Computer Science", "Dr.Jonh");
		
		University.Department ee = university.new Department("Electrical Engineering", "Dr.Scott");
		cs.displayDepartmentDetails();
		ee.displayDepartmentDetails();
	}
}



















