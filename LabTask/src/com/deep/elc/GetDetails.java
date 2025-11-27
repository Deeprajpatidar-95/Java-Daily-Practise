package com.deep.elc;

import java.util.Scanner;

import com.deep.blc.DetailsStudents;

public class GetDetails {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a roll num : ");
		int roll = Integer.parseInt(sc.nextLine());
		System.out.println("Enter a name : ");
		String name = sc.nextLine();
		System.out.println("Enter your fees"); 
		double fees = Double.parseDouble(sc.nextLine());
		System.out.println("Student details is : "+DetailsStudents.getStudentDetails(roll, name, fees));
		sc.close();
	}

}
