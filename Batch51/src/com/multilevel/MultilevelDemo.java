package com.multilevel;

import java.util.Scanner;

class Student 
{
	protected int id;
	protected String name;
	protected String address;
	
	public Student(int id, String name, String address)
	{
		this.id = id;
		this.name = name;
		this.address = address;
	}

//	@Override
//	public String toString() 
//	{
//		return "Student [id=" + id + ", name=" + name + ", address=" + address + "]";
//	}
	
	public void display1()
	{
		System.out.println("Student ID :"+this.id);
		System.out.println("Student Name :"+this.name);
		System.out.println("Student Address :"+this.address);
	}
}

class Science extends Student
{
	protected int phy;
	protected int che;
	
	public Science(int id, String name, String address, int phy, int che)
	{
		super(id, name, address);
		this.phy = phy;
		this.che = che;
	}

//	@Override
//	public String toString()
//	{
//		return super.toString()+"Science [phy=" + phy + ", che=" + che + "]";
//	}		
	
	public void display2()
	{
		System.out.println("Phy Marks :"+phy);
		System.out.println("CHE Marks :"+che);
	}
}

class PCM extends Science
{
	protected int math;
	
	public PCM(int id, String name, String address, int phy, int che, int math)
	{
		super(id, name, address, phy, che);
		this.math = math;
	}

//	@Override
//	public String toString() 
//	{
//		return super.toString()+"PCM [math=" + math + "]";
//	}
	
	public void display3()
	{
		System.out.println("Maths Marks is :"+math);
	}
	
	
	public void getTotalMarks()
	{
		int total = this.phy+this.che+this.math;
		System.out.println("Total marks is :"+total);
	}
}

public class MultilevelDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter ID :");
		int id = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Name :");
		String name = sc.nextLine();
		
		System.out.print("Enter Address :");
		String address = sc.nextLine();
		
		System.out.print("Enter PHY Marks :");
		int phy = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Che Marks :");
		int che = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Math Marks :");
		int math = Integer.parseInt(sc.nextLine());
		
		PCM p = new PCM(id, name, address, phy, che, math);
		System.out.println();
		p.display1();
		p.display2();
		p.display3();
		p.getTotalMarks();
		sc.close();
		
	}
}
