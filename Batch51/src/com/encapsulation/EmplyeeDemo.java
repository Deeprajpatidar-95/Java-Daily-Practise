package com.encapsulation;

import java.util.Scanner;

public class EmplyeeDemo 
{
	 public static void main(String[] args) 
	 
	 {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Employee Name :");
		String name = sc.nextLine();
		
		System.out.print("Enter Employee Salary :");
		double salary = Double.parseDouble(sc.nextLine());
		
		Employee e1 = new Employee(name, salary);
		System.out.println(e1);
		
		System.out.print("Enter Increment Amount :");
		double increment = Double.parseDouble(sc.nextLine());
		
		e1.setSalary(e1.getSalary() + increment);
		System.out.println(e1);
		sc.close();
		
   	}
}
