package com.scenario_based;

import java.util.Scanner;

public class CreditCardApp 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Customer Name :");
		String name = sc.nextLine();
		
		System.out.print("Enter Customer Credit Point :");
		int creditPoint = Integer.parseInt(sc.nextLine());
		
		Customer c = new Customer(name, creditPoint);
		CardType offredCard = CardOnOffer.getOffredCard(c);
		
		System.out.println(offredCard);
		sc.close();
	}
}
