package com.single_level_inheritance;

import java.util.Scanner;

class TemporaryEmployee
{
	protected int id;
	protected String name;
	protected double salary;
	
	public TemporaryEmployee(int id, String name, double salary)
	{
		super();
		this.id = id;
		this.name = name;
		this.salary= salary;
	}
}

class PermanentEmployee extends TemporaryEmployee
{
	protected String departement;
	protected String designation;
	
	public PermanentEmployee(int id, String name, double salary, String department, String designation)
	{
		super(id, name, salary);
		this.departement = department;
		this.designation = designation;
	}

	@Override
	public String toString() 
	{
		return "PermanentEmployee [id=" + id + ", name=" + name + ", salary=" + salary + ", departement=" + departement
				+ ", designation=" + designation + "]";
	}
}

public class SingleLevelInheritance 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the ID :");
		int id = Integer.parseInt(sc.nextLine());
		
		System.out.println("Enter the Name:");
		String name = sc.nextLine();
		
		System.out.println("Enter the Salary :");
		double salary = Double.parseDouble(sc.nextLine());
		
		System.out.println("Enter the Departement :");
		String department = sc.nextLine();
		
		System.out.println("Enter the Designation :");
		String designation = sc.nextLine();
		
		PermanentEmployee p1 = new PermanentEmployee(id, name, salary, department, designation);
		System.out.println(p1);
		sc.close();
	}

}
