package com.deep.elc;

import java.util.Scanner;

import com.deep.blc.Circle;

public class FindAreaOfCircle 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a no : ");
		double radius = Double.parseDouble(sc.nextLine());
		String areaOfCircle = Circle.getAreaOfCircle(radius);
		double area = Double.parseDouble(areaOfCircle);
		System.out.printf("Area is %.2f",area);
		sc.close();
	}
}
