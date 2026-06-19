//package com.method_overriding;
//
//class Payment
//{
//	public void makePayment()
//	{
//		System.out.println("Generic Payment!!!!!");
//	}
//}
//class DebitCard extends Payment
//{
//	public void makePayment()
//	{
//		System.out.println("Making a Payment thorugh debit card!!!");
//	}
//}
//class CreditCard extends Payment
//{
//	public void makePayment()
//	{
//		System.out.println("Making a payment through credit card!!!!");
//	}
//}
//class UPI extends Payment
//{
//	public void makePayment()
//	{
//		System.out.println("Making payment through UPI!!!");
//	}
//}
//
//public class OverridingDemo2 
//{
//	public static void main(String[] args) 
//	{
//		Payment p = null;
//		
//		p = new DebitCard();
//		p.makePayment(); // Dynamic method dispatch
//		
//		p = new CreditCard();
//		p.makePayment(); // Dynamic method dispatch
//		
//		p = new UPI();
//		p.makePayment(); // Dynamic method dispatch
//	}
//}
