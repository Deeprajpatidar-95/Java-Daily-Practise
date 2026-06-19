package com.functional_interface;

import java.util.function.BiConsumer;

record Customer5(String name, Double salary, Integer crediScore, Integer age)
{
	public void processLoanApproval(Double loanAmount)
	{
		BiConsumer<Customer5, Double> isEligible = (cust, loan) ->
		{
			if(cust.salary()>30000 && cust.crediScore()>750 && cust.age()>23 && loan<=cust.salary()*8)
			{
				IO.println("Eligible...");
			}
			else
			{
				IO.println("Not..");
			}
		};
		isEligible.accept(this, loanAmount);
	}
}

public class LoanApprovalWithBiConsumer 
{
	public static void main(String[] args)
	{
		Customer5 c = new Customer5("Deepraj", 40000.0, 760, 25);
		double loanamt = Double.parseDouble(IO.readln("Enter loan amt : "));
		c.processLoanApproval(loanamt);
	}
}
