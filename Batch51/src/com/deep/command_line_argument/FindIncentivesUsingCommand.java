package com.deep.command_line_argument;

public class FindIncentivesUsingCommand {

	public static void main(String[] args) {
		int bill = Integer.parseInt(args[0]);
//		int bill = 12000;
		double discount=0, pay=0;
		int per=0;
		if(bill<5000)
		{
			 discount = bill*5/100;
			 pay = bill-discount;
			 per = 5;
			 
		}
		else if(bill>=5000 && bill<10000)
		{
			discount = bill*10/100;
			 pay = bill-discount;
			 per = 10;
		}
		 else if (bill>=10000)
		{
			discount = bill*15/100;
			 pay = bill-discount;
			 per = 15;
		}
//		System.out.println("Discount "+per+"% Discount amount :"+discount+ " Amount pay :"+pay);
		System.out.println("Discount %:"+per);
        System.out.println("Discount Amount:"+discount);
        System.out.println("Amount Payable :"+pay);
	}

}
