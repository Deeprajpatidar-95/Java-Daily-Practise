package com.deep.oop;

import java.util.Scanner;

public class StudentDemo {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		for(int i=1; i<=3; i++)
		{
			Student Deep = new Student();
			System.out.print("Enter roll number :");
			int roll = Integer.parseInt(sc.nextLine());
			
			System.out.print("Enter name :");
			String name = sc.nextLine();
			
			System.out.print("Enter Address :");
			String addr = sc.nextLine();
			
			Deep.setStudentData(roll, name, addr);
			Deep.getStudentData();
		}
		
		sc.close();
	}

}
