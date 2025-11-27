package com.deep_copy;

import java.util.Scanner;

public class BankAccountDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Account Num :");
		int accNum = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Account Holder Name :");
		String name = sc.nextLine();
		
		System.out.print("Enter Balance :");
		double balance = Double.parseDouble(sc.nextLine());
		
		BankAccount b1 = new BankAccount();
		BankAccount b2 = new BankAccount(accNum, name, balance);
		
		b1.setAccNum(accNum);
		b1.setName(name);
		b1.SetBalance(balance);
		
		System.out.println();
		System.out.println("Before Modifing :");
		b1.display();
		System.out.println("Interest = "+b1.calculateInterest());
		System.out.println();
		b2.display();
		System.out.println("Interest = "+b2.calculateInterest());
		
		
		System.out.println();
		
		System.out.print("Enter Account Num :");
		int accNumber = Integer.parseInt(sc.nextLine());
	
		System.out.print("Enter Account Holder Name :");
		String nameHolder = sc.nextLine();
		
		System.out.print("Enter Balance :");
		double balanceAcc = Double.parseDouble(sc.nextLine());
		
		b2.setAccNum(accNumber);
		b2.setName(nameHolder);
		b2.SetBalance(balanceAcc);
		
		System.out.println();
		System.out.println("After Modifing :");
		
		b1.display();
		System.out.println("Interest = "+b1.calculateInterest());
		System.out.println();
		b2.display();
		System.out.println("Interest = "+b2.calculateInterest());
		sc.close();
	}
}


/*
 * Description:

Create a BankAccount (Business Logic Class) to store account details.

Non-static Fields:
Field Name	  Data Type	Access Modifier
accountNumber	int	     private
accountHolder	String	 private
balance	        double	 private
Constructors:

Parameterized Constructor — to initialize all fields.

Copy Constructor (Deep Copy) — to create a new independent object.

Methods:

Getters and Setters for all fields.

Method:

public double calculateInterest()


Condition:

If balance >= 100000 → 7% interest

If balance >= 50000 && balance < 100000 → 5% interest

Else → 3% interest

toString() method — should display all details including interest amount.

Execution Class (BankDemo):

Take input from user for account details.

Create first object acc1.

Create a deep copy acc2 using the copy constructor.

Modify the balance of acc2.

Print both before and after modification — to show deep copy works properly.

✅ Expected Output:
Enter Account Number : 101
Enter Account Holder Name : Rahul
Enter Balance : 75000

Before modifying:
Account 1 : No = 101, Name = Rahul, Balance = 75000.0, Interest = 3750.0
Account 2 : No = 101, Name = Rahul, Balance = 75000.0, Interest = 3750.0

Enter new balance for Account 2 : 120000

After modifying:
Account 1 : No = 101, Name = Rahul, Balance = 75000.0, Interest = 3750.0
Account 2 : No = 101, Name = Rahul, Balance = 120000.0, Interest = 8400.0
 */




