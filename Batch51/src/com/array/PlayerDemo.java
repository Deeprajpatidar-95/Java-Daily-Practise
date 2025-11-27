package com.array;

import java.util.Scanner;

class Player
{
	private int id;
	private String name;
	private double price;
	
	public Player(int id, String name, double price)
	{
		this.id = id;
		this.name = name;
		this.price = price;
	}
	
	public void display()
	{
		System.out.println();
		System.out.println("Player ID is :"+id);
		System.out.println("Player Name is :"+name);
		System.out.println("Player Base Price is :"+price);
	}
}

public class PlayerDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size of the player Object :");
		int size = Integer.parseInt(sc.nextLine());
		
		Player players[] = new Player[size];
		
		for(int i=0; i<players.length; i++)
		{
			System.out.print("Enter Player ID :");
			int id = Integer.parseInt(sc.nextLine());
			
			System.out.print("Enter Player Name :");
			String name  = sc.nextLine();
			
			System.out.print("Enter Player Base Price :");
			double price = Double.parseDouble(sc.nextLine());
			
			System.out.println("");
			players[i] = new Player(id, name, price);
		}
		
		for(Player player : players)
		{
			player.display();
		}
		sc.close();
	}
}


















