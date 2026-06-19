package com.polymorphic_behavior;


class Payment
{
	public double makePayment(double amount)
	{
		return 0.0;
	}
}
class CreditCard extends Payment
{
	@Override
	public double makePayment(double amount)
	{
		return amount;
	}
	public void offer()
	{
		System.out.println("Make payment through credit card and get 2 days holidays package in GOA");
	}
}
class DebitCard extends Payment
{
	@Override
	public double makePayment(double amount)
	{
		return amount;
	}
}
class UPI extends Payment
{
	public double makePayment(double amount)
	{
		return amount;
	}
	public void offer()
	{
		System.out.println("Make a payment through UPI and get 1000Rs cashback");
	}
}

public class PolymorphicBehaviorDemo4 
{
	public static void main(String[] args) 
	{
		Payment p = null;
		p = new CreditCard();
		paymetnGateway(p);
		
		System.out.println("-----------------");
		p = new DebitCard();
		paymetnGateway(p);
		
		System.out.println("-----------------");
		
		p = new UPI();
		paymetnGateway(p);
		System.out.println("-----------------");
		
	}
	public static void paymetnGateway(Payment payment)
	{
		if(payment instanceof CreditCard card)
		{
			double amount  = card.makePayment(25000);
			System.out.println("Making payment of "+amount+" through Credit card");
			card.offer();
		}
		else if(payment instanceof DebitCard card) 
		{
			double amount = card.makePayment(12000);
			System.out.println("Making payment of "+amount+" through debit card");
		}
		else if(payment instanceof UPI card)
		{
			double amount = card.makePayment(30000);
			System.out.println("Making payment of "+amount+" through UPI");
			card.offer();
		}
	}
}
