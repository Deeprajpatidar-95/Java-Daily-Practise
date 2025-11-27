package com.constructor_overloading;

import java.util.Scanner;

public class AdditionDemo 
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter no 1 :");
//		int no1 = Integer.parseInt(sc.nextLine());
		String no1 = sc.nextLine();
		
		System.out.println("Enter no 2 :");
//		int no2 = Integer.parseInt(sc.nextLine());
		String no2 = sc.nextLine();
		
		Addition a1 = new Addition(no1, no2);
		System.out.println(a1);
		sc.close();
	}
}
