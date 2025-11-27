package com.deep.elc;

import java.util.Scanner;

import com.deep.blc.Manager;

public class ManagerDemo 
{

	public static void main(String[] args) 
	{
		Manager Deep = new Manager();
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter manager ID :");
		int id = Integer.parseInt(sc.nextLine());
		
		System.out.println("Enter manager name :");
		String name = sc.nextLine();
		
		System.out.println("Enter manager salary :");
		double salary = Double.parseDouble(sc.nextLine());
		
		Deep.setManagerData(id, name, salary);
	
		System.out.println(Deep);
		sc.close();
	}

}
