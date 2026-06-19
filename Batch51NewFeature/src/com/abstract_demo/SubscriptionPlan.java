package com.abstract_demo;

abstract class Subscription
{
	private String userName;
	private String planName;
	private double monthlyPrice;
	
	
	public Subscription(String userName, String planName, double monthlyPrice) 
	{
		super();
		this.userName = userName;
		this.planName = planName;
		this.monthlyPrice = monthlyPrice;
	}


	public String getUserName() 
	{
		return userName;
	}


	public void setUserName(String userName) 
	{
		this.userName = userName;
	}


	public String getPlanName() 
	{
		return planName;
	}


	public void setPlanName(String planName) 
	{
		this.planName = planName;
	}


	public double getMonthlyPrice() 
	{
		return monthlyPrice;
	}


	public void setMonthlyPrice(double monthlyPrice) 
	{
		this.monthlyPrice = monthlyPrice;
	}
	
	
	public abstract void calculateYearlyPrice();
}

//class PremiumSubscription extends Subscription
//{
//	
//}


public class SubscriptionPlan 
{
	public static void main(String[] args) 
	{
				
	}
}



/*
 * Problem Statement

Create an abstract class Subscription with:

userName (String)

planName (String)

monthlyPrice (double)

Methods:

Constructor

Getters/Setters

abstract calculateYearlyPrice()

Subclasses:
PremiumSubscription

Extra field: extraScreens

Yearly price = monthlyPrice * 12 + extraScreens * 500

BasicSubscription

Yearly price = monthlyPrice * 12

Extra Rule:

If extraScreens > 5, add penalty: +1000

ELC Output Example:
User: Ravi, Yearly Plan: Premium, Amount: 8500
User: Kiran, Yearly Plan: Basic, Amount: 4800
 */













