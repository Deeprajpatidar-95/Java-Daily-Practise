package com.deep.elc;

import java.util.Scanner;

import com.deep.blc.Circle;

public class GetCircleArea {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a radius : ");
		double area = Double.parseDouble(sc.nextLine());
		System.out.println("Enter name  :");
		String name  = sc.nextLine();
		Circle.getAreaOfCirlce(area);
		System.out.println("My name is : "+Circle.getName(name));
		sc.close();
	}

}
