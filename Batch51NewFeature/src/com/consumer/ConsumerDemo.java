package com.consumer;

import java.util.function.Consumer;

record Product(Integer id, String name, Double price)
{
}

public class ConsumerDemo 
{
	public static void main(String[] args) 
	{
		Consumer<Integer> c1 = num -> IO.println("Integer Object :"+num);
		c1.accept(12);
		
		Consumer<Double> c2 = dbl -> IO.println("Double Object :"+dbl);
		c2.accept(12D);
		
		Consumer<String> c3 = str -> IO.println("String Object :"+str);
		c3.accept(new String("Java"));
		
		Consumer<Product> c4 = prod -> IO.println("Product Object :"+prod);
		c4.accept(new Product(1, "Laptop", 96000D));
	}
}
