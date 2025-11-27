package com.aggregation;

//AggregationDemo1

public class Customer 
{
	private int custId;
	private String custName;
	private String phone;
	
	public Customer(int custId, String custName, String phone)
	{
		this.custId = custId;
		this.custName = custName;
		this.phone = phone;
	}
	
//	public String toString() 
//	{
//		return "Customer [custId=" + custId + ", custName=" + custName + ", phone=" + phone + "]";
//	}
	
	public void display()
	{
		System.out.println("Customer ID is :"+custId);
		System.out.println("Customer Name is :"+custName);
		System.out.println("Customer Phone Num is :"+phone);
	}
	
	
}
