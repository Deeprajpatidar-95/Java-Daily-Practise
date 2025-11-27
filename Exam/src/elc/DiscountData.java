package elc;

import java.util.Scanner;

import blc.Discount;

public class DiscountData 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter customer name :");	
		String name = sc.nextLine();
		System.out.print("Enter Bill amount : :");
		double bill = Double.parseDouble(sc.nextLine());
		
		System.out.println("------BILL SUMMARY--------");
		System.out.println("Customer name : "+name);
		System.out.println("Orginal bill : "+bill);
		System.out.println("Amount after discount : "+Discount.calculateDiscount(bill));
		sc.close();
	}

}
