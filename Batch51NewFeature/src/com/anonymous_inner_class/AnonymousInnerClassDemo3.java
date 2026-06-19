package com.anonymous_inner_class;

abstract class Payment
{
	public abstract void makePayment();
}

public class AnonymousInnerClassDemo3 
{
	public static void main(String[] args) 
	{
		Payment credit = new Payment()
		{
			public void makePayment()
			{
				IO.println("Payment through Credit Card...");
			}
		};
		credit.makePayment();
		
		Payment debit = new Payment()
		{
			public void makePayment()
			{
				IO.println("Payment through Debit Card...");
			}
		};
		debit.makePayment();
		
		Payment UPI = new Payment()
		{
			public void makePayment()
			{
				IO.println("Payment through UPI...");
			}
		};
		UPI.makePayment();
	}
}
