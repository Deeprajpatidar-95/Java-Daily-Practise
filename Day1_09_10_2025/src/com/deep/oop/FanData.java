package com.deep.oop;

import java.util.Scanner;

public class FanData 
{

	public static void main(String[] args)
	{
		Fan powerCrew = new Fan();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter fan name : ");
		String name = sc.next();
		System.out.println("Enter the wings : ");
		int wings = sc.nextInt();
		System.out.println("Enter the coil : ");
		String coil = sc.next();
		
		
		powerCrew.coil = coil;
		powerCrew.name = name;
		powerCrew.wings = wings;
		
		powerCrew.switchOn();
		powerCrew.switchOff();
		sc.close();
	}

}
