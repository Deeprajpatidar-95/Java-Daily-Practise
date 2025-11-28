package com.method_overloading_question;

import java.util.Scanner;

class Bank {
	private double balance = 50000;

	public void deposite(int amount) {
		balance = amount+balance;
		System.out.println("Deposited : "+amount);
		System.out.println("Total balance :" + balance);
	}

	public void deposite(int amount, String note) {
		balance += amount;
		System.out.println("Deposited :" + amount + " | Note :" + note);
	}

	public void deposite(double amount) {
		balance += amount;
		System.out.println("Deposited :" + amount);
	}

	public void withdraw(double amount) {
		if (amount <= balance) {
			balance -= amount;
			System.out.println("Withdraw :" + amount);
		} else {
			System.out.println("Insufficient Balance!");
		}
	}

	public void showBalance() {
		System.out.println("Current Balance :" + balance);
	}
}

public class BankApplication {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Bank b = new Bank();
		while (true) {
			System.out.println("\n--- BANK MENU ---");
			System.out.println("1. Deposit (int)");
			System.out.println("2. Deposit (int + note)");
			System.out.println("3. Deposit (double)");
			System.out.println("4. Withdraw");
			System.out.println("5. Check Balance");
			System.out.println("6. Exit");
			System.out.println("Enter choice :");
			int choice = Integer.parseInt(sc.nextLine());

			switch (choice) {

			case 1: {
				System.out.print("Enter Depositted amount :");
				int amt = Integer.parseInt(sc.nextLine());
				b.deposite(amt);
				break;
			}
			case 2: {
				System.out.print("Enter Depositted amount :");
				int amt = Integer.parseInt(sc.nextLine());
				System.out.print("Enter note :");
				String note = sc.nextLine();
				b.deposite(amt, note);
				break;
			}
			case 3: {
				System.out.print("Enter Deposited amount :");
				double amt = Double.parseDouble(sc.nextLine());
				b.deposite(amt);
				break;
			}
			case 4: {
				System.out.print("Enter withdraw amount :");
				double amt = Double.parseDouble(sc.nextLine());
				b.withdraw(amt);
				break;
			}
			case 5: {
				b.showBalance();
				break;
			}
			case 6: {
				System.out.println("Thank you for using the bank!");
				return;
			}
			default:
				System.out.println("Invalid choice");

			}
			sc.close();

		}
	}
}
