package com.functional_interface;

import java.util.function.BiPredicate;

record Customer3(Double salary, Integer creditScore, Integer age, Integer existingLoan)
{
	
}

public class LoanApprovalBiPredicate
{
	public static void main(String[] args) 
	{
		double salary = Double.parseDouble(IO.readln("Enter Salary : "));
		int creditScore = Integer.parseInt(IO.readln("Enter Credit Score : "));
		int age = Integer.parseInt(IO.readln("Enter Age : "));
		int existingLoan = Integer.parseInt(IO.readln("Enter Existing Loan : "));
		
		double loanReq = Double.parseDouble(IO.readln("Enter request Loan : "));
		
		Customer3 customer = new Customer3(salary, creditScore, age, existingLoan);
		
		BiPredicate<Customer3, Double> isEligible = (cust, reqLoan) -> 
		{
			if(cust.salary()>=reqLoan && cust.creditScore()>=700 && cust.age()>=21 && cust.age()<=60 && cust.existingLoan()<=200000)
			{
				return true;
			}
			else
			{
				return false;
			}
		};
		IO.println(isEligible.test(customer, loanReq));
	}
}



/*
 * HARD – 4: Loan Approval (Multi Condition)

Class: Customer(salary, creditScore, age, existingLoan)

Requirement:
BiPredicate<Customer, Double>

Salary ≥ given amount

Credit score ≥ 700

Age between 21 and 60

Existing loan ≤ 2,00,000

✅ Test Cases
Salary	Score	Age	 Loan	 Req Sal	Expected
60000	750	    30	 100000	 50000	      true
40000	800	    35	 150000	 50000	      false
70000	680	    40	 100000	 50000	      false
80000	720	    62	 0	     50000
*/
