package com.deep.elc;

import java.util.Scanner;

import com.deep.blc.Table;

public class PrintTabl {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a num");
		int num = sc.nextInt();
		System.out.println("Table is : "+Table.printTable(num));
		sc.close();
	}

}
