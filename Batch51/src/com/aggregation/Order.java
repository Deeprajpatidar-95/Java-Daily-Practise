package com.aggregation;

//AggregationDemo1

public class Order 
{
	private int orderId;
	private String orderName;
	private double amount;
	private Customer customer;
	
	public Order(int orderId, String orderName, double amount, Customer customer)
	{
		this.orderId = orderId;
		this.orderName = orderName;
		this.amount = amount;
		this.customer = customer;
	}

//	public String toString() 
//	{
//		return "Order [orderId=" + orderId + ", orderName=" + orderName + ", amount=" + amount + ", customer="
//				+ customer + "]";
//	}
	
	public void display()
	{
		System.out.println("Order ID is :"+orderId);
		System.out.println("Order Name is :"+orderName);
		System.out.println("Order Amount is :"+amount);
		customer.display();
		//System.out.println(customer);
	}
	
	
}
