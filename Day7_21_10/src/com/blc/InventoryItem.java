package com.blc;

public class InventoryItem 
{
	private  String itemName;
	private double pricePerUnit;
	private int quantityStock;
	
	public InventoryItem(String itemName, double pricePerUnit, int quantityStock)
	{
		this.itemName = itemName;
		this.pricePerUnit = pricePerUnit;
		this.quantityStock = quantityStock;
	}
	
	public void setName(String itemName)
	{
		this.itemName = itemName;
	}
	
	public String getName()
	{
		return itemName;
	}
	
	public void setPricePerUnit(double pricePerUnit)
	{
		this.pricePerUnit = pricePerUnit;
	}
	
	public double getPricePerUnit()
	{
		return pricePerUnit;
	}
	
	public void setQuantityStock(int quantityStock)
	{
		this.quantityStock = quantityStock;
	}
	
	public int getQuantityStock()
	{
		return quantityStock;
	}
	
	public double calculateTotalValue()
	{
		return pricePerUnit*quantityStock;
	}
	
	public void displayData()
	{
		System.out.println();
		System.out.println("Updated Inventory Item Details :");
		System.out.println("Item Name :"+itemName);
		System.out.println("Price per unit :"+pricePerUnit);
		System.out.println("Quantity in stock :"+quantityStock);
	}
}


















