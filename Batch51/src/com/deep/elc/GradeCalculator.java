package com.deep.elc;

import java.util.Scanner;

import com.deep.blc.Student;

public class GradeCalculator 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a marks : ");
		double marks = Double.parseDouble(sc.nextLine());
		System.out.println(Student.calculateGrade(marks));
		sc.close();
	}
}
