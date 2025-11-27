package com.elc;

import java.util.Scanner;

import com.blc.Car;

public class CarDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Car Model :");
		String model = sc.nextLine();
		
		System.out.println("Enter Car Manufacturing year :");
		int year = Integer.parseInt(sc.nextLine());
		
		System.out.println("Enter car Price :");
		double price = Double.parseDouble(sc.nextLine());
		
		Car Honda = new Car(model, year, price);
		
		System.out.println(Honda);
		sc.close();
	}
}
