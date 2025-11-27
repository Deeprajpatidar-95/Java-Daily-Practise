package com.pass_by_value;

import java.util.Scanner;

public class EmployeeDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Employee Salary :");
		double salary = Double.parseDouble(sc.nextLine());
		
		Employee e1 = new Employee(salary);
		System.out.println("E1 salary :"+e1.getSalary());
		
		accept(e1);
		System.out.println("E2 Salary :"+e1.getSalary());
		sc.close();
	}
	
	public static void accept(Employee emp)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter New Employee Salary :");
		double salar = Double.parseDouble(sc.nextLine());
		emp = new Employee(salar);
		emp.setSalary(salar);
		System.out.println("Emp Salary :"+emp.getSalary());
		sc.close();
	}
}
