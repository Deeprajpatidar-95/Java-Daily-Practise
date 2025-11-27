package com.deep.elc;

import java.util.Scanner;
import com.deep.blc.FindCircle;

public class GetAreaOfCircle {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the radius : ");
		double rad = Double.parseDouble(sc.nextLine());
		System.out.println("Area of circle is : "+FindCircle.getArea(rad));
		sc.close();
	}
}
