package com.deep.scanner_demo;

import java.util.Scanner;
public class ReadStudentData {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your roll : ");
		int roll = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter your name : ");
		String name = sc.nextLine();
		
		System.out.print("Enter your fees : ");
		double fees = Double.parseDouble(sc.nextLine());
		
		System.out.println("Your roll number is : "+roll);
		System.out.println("Your name  is : "+name);
		System.out.println("Your fees is : "+fees);
		sc.close();
	}

}
