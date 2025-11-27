package com.array;

import java.util.Scanner;

class Product
{
	private int id; 
	private String name;
	private double price;
	
	
	public Product(int id, String name, double price) 
	{
		this.id = id;
		this.name = name;
		this.price = price;
	}
	
	public void setId(int id)
	{
		this.id = id;
	}
	public int getId()
	{
		return id;
	}

	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", price=" + price + "]";
	}
}


public class ProductDemo
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number of Products :");
		int n = Integer.parseInt(sc.nextLine());
		
		Product pro[] = new Product[n];
		
		for(int i=0; i<pro.length; i++)
		{
			System.out.println("Enter details for product "+(i+1)+" :");
			System.out.print("Enter Product ID :");
			int id = Integer.parseInt(sc.nextLine());
			
			System.out.print("Enter Produtc Name :");
			String name = sc.nextLine();
			
			System.out.print("Enter Produtc Price :");
			double price = Double.parseDouble(sc.nextLine());
			
			System.out.println();
			pro[i] = new Product(id, name, price);
		}
		
			System.out.print("Enter Product ID to Search :");
			int searchId = sc.nextInt();
			boolean isFound = false;
			for(Product p : pro)
			{
				if(searchId==p.getId())
				{
				  System.out.println();
				  System.out.println("Product Found : "+p);
				  isFound = true;
				   break;
				}
			}
	        if(!isFound)
	        {
			System.out.println();
			System.out.println("Product with Id "+ searchId +" Not Found");
	        }
			sc.close();
			
	}
}

/*
 * Develop an array for Custom class object.

Coding requirement :
--------------------
Create a BLC class called Product.

Attributes/Properties/Fields [tightly encapsulated]

id, name and price

Take a parameetrized constructor to initialize all the fields.

Take getter method for id field.

Generate toString() method.

Take an ELC class called ProductArrayDemo with main method.

Create Scanner class object to initialize product array dynamically. [User choice] 

Take a for loop to initialize the product array with user input.

We need to search the Prodcut from product array based on the product id, With the help of Scanner class ask user to input id value, using for each loop, search whether the given id product is available or not. [see test cases for more details]

If product is available based on the given id, print the product object otherwise print 
product object is not available with the given id. [Product id is working as a primary key]

Sample Output :
----------------
Test Case 1 :
--------------
Enter number of products: 3

Enter details for Product 1:
Enter Product ID: 111
Enter Product Name: Camera
Enter Product Price: 67890

Enter details for Product 2:
Enter Product ID: 222
Enter Product Name: Laptop
Enter Product Price: 89000

Enter details for Product 3:
Enter Product ID: 333
Enter Product Name: Mobile
Enter Product Price: 75000

Enter Product ID to search: 222

Product Found: Product [id=222, name=Laptop, price=89000.0]

Test case 2 :
-------------
Enter number of products: 3

Enter details for Product 1:
Enter Product ID: 111
Enter Product Name: Camera
Enter Product Price: 78908

Enter details for Product 2:
Enter Product ID: 222
Enter Product Name: Mobile
Enter Product Price: 56789

Enter details for Product 3:
Enter Product ID: 333
Enter Product Name: Laptop
Enter Product Price: 78908

Enter Product ID to search: 4

Product with ID 4 not found.

 */
