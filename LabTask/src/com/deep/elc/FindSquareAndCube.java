package com.deep.elc;

import java.util.Scanner;

import com.deep.blc.SquareAndCube;

public class FindSquareAndCube {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number : ");
		int sum = Integer.parseInt(sc.nextLine());
		System.out.println("The result is : "+SquareAndCube.getSquareAndCube(sum));
		sc.close();
	}

}
