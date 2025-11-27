package com.copy_constructor;

import java.util.Scanner;

public class DollDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Doll Name :");
		String dollName = sc.nextLine();
		
		System.out.print("Enter Doll Heigth :");
		double height = Double.parseDouble(sc.nextLine());
		
		Doll d1 = new Doll(dollName, height);
		System.out.println(d1);
		
		Doll d2 = new Doll(d1);
		System.out.println(d2);
		sc.close();
	}
}
