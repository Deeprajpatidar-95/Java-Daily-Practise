package com.elc;

import java.util.Scanner;

import com.blc.ElectricityBill;

public class ElectricityBillDemo 
{
	public static void main(String[] args) 
	{
		ElectricityBill rate = new ElectricityBill();
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Consumer ID :");
		int id = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Consumer Name :");
		String name = sc.nextLine();
		
		System.out.println("Enter Units Consumed  :");
		double units = Double.parseDouble(sc.nextLine());
		
		rate.setConsumerData(id, name, units);
		
		System.out.println("----------Electricity Bill Details----------");
		System.out.println(rate);
		
		rate.calculateBillAmount();
		sc.close();
	}
}
