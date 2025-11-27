package com.deep.elc;

import java.util.Scanner;

import com.deep.blc.Employee;

public class EmployeeDemo 
{
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		for (int i=1; i<=3; i++)
		{
			Employee e1 = new Employee();
			System.out.print("Enter Employee ID :");
			int id = Integer.parseInt(sc.nextLine());
			System.out.print("Enter Employee Name :");
			String name = sc.nextLine();
			System.out.println("Enter Employee Salary :");
			double salary = Double.parseDouble(sc.nextLine());
			
			e1.setEmployeeData(id, name, salary);
			e1.getEmployeeData();
			 e1.findGrade();	
		}
		sc.close();
	}

}
