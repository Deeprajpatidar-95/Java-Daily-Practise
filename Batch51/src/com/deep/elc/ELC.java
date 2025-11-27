package com.deep.elc;

import java.util.Scanner;

import com.deep.blc.Calculate;
import com.deep.blc.Rectangle;

public class ELC 
{

	public static void main(String[] args) 
	{
		Calculate.doSUm(12, 10);
		Rectangle.getAreaOfRact(4, 5);
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter x value :");
		int x = Integer.parseInt(sc.nextLine());
		System.out.print("Enter y value :");	
		int y = Integer.parseInt(sc.nextLine());	
		
		Calculate.doSUm(x, y);
		Rectangle.getAreaOfRact(x, y);
		sc.close();
	}
	

}
