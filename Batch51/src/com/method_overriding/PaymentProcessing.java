package com.method_overriding;

class Payment1
{
	public void processPayment()
	{
		System.out.println("Processing payment");
	}
}

class CreditCardPayment1 extends Payment1
{	
	@Override
	public void processPayment()
	{
		System.out.println("Processing Credit card payment");
	}
}
class DebitCardPayment1 extends Payment1
{	
	@Override
	public void processPayment()
	{
		System.out.println("Processing Debit card payment");
	}
}
class UPIPayment1 extends Payment1
{	
	@Override
	public void processPayment()
	{
		System.out.println("Processing UPI payment");
	}
}

public class PaymentProcessing 
{
	public static void main(String[] args) 
	{
		CreditCardPayment1 credit = new CreditCardPayment1();
		DebitCardPayment1 debit = new DebitCardPayment1();
		UPIPayment1 upi = new UPIPayment1();
		
		PaymentProcessing.paymentGateway(credit, debit, upi);
	}
	
	public static void paymentGateway(Payment1 ...payments)
	{
		for(Payment1 payment : payments)
		{
			payment.processPayment();
		}
	}

}
