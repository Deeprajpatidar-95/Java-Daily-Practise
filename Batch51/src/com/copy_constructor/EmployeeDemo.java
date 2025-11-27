package com.copy_constructor;

import java.util.Scanner;

public class EmployeeDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Employee ID :");
		int employeeId = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Employee Name :");
		String employeeName = sc.nextLine();
		
		Employee e1 = new Employee(employeeId, employeeName);
		System.out.println(e1);
		
		System.out.println();
		
		ManagerEmployee m1 = new ManagerEmployee(e1);
		System.out.println(m1);
		sc.close();
	}
}
