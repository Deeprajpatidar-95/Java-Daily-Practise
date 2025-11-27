package elc;

import java.util.Scanner;

import blc.Product;

public class ProductDemo 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		for(int i=1;i<=3;i++)
		{
		Product p1 = new Product();
		
		System.out.print("Enter Product ID : ");
		int pid = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter product name : ");
		String pname = sc.nextLine();
		
		System.out.print("Enter product price : ");
		double pprice = Double.parseDouble(sc.nextLine());
		
		p1.setProductData(pid, pname, pprice);
		p1.getProductData();
		}
		sc.close();
	}

}
