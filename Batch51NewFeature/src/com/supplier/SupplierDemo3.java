package com.supplier;

import java.util.function.Supplier;

record Product(Integer id, String name, Double price)
{
}

public class SupplierDemo3 
{
	public static void main(String[] args) 
	{
		Supplier<Product> s3 = () ->
		{
			var id = Integer.parseInt(IO.readln("Enter Product ID : "));
			var name = IO.readln("Enter Product name : ");
			var price = Double.parseDouble(IO.readln("Enter product Price : "));
			
			return new Product(id, name, price);
		};
		
		 Product product = s3.get();
		IO.println(product);
	}
}
