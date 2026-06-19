package com.functional_interface;

import java.util.function.Function;

record LoanApplicant(String name, Double monthlyIncome, Integer creditscore, Integer age, Integer existingLoans)
{
	public Integer calculateEligibilityScore()
	{
		
		Function<LoanApplicant, Integer> eligible = (applicant) ->
		{
		int score=0;
		//MonthlyIncome
		if(applicant.monthlyIncome()>=60000)
		{
			score+=30;
		}
		else if(monthlyIncome()>40000 && monthlyIncome()<60000)
		{
			score+=20;
		}
		else
		{
			score+=10;
		}
		
		//CrediScore
		if(creditscore()>=750)
		{
			score+=30;
		}
		else if(creditscore()>650 && creditscore()<=749)
		{
			score+=20;
		}
		else
		{
			score+=5;
		}
		
		//Age
		if(age()>25 && age()<55)
		{
			score+=20;
		}
		else
		{
			score+=10;
		}
		
		//Existing Loan
		if(existingLoans()==0)
		{
			score+=20;
		}
		else if(existingLoans()>=1 && existingLoans()<=2)
		{
			score+=10;
		}
		else
		{
			score+=0;
		}
		
		return score;
	};
	return eligible.apply(this);
	} 
}

public class LoanEligibilityWithFunction 
{
	public static void main(String[] args) 
	{
		String name = IO.readln("Enter Customer Name : ");
		double monthly = Double.parseDouble(IO.readln("Enter Monthly Income : "));
		int creditScore = Integer.parseInt(IO.readln("Enter Credit Score : "));
		int age = Integer.parseInt(IO.readln("Enter Age : "));
		int loans = Integer.parseInt(IO.readln("Enter Existing Loans : "));
		
		LoanApplicant l = new LoanApplicant(name, monthly, creditScore, age, loans);
		
		int score = l.calculateEligibilityScore();
		
		IO.println("Eligibility Score : "+score);
		
		if(score>=70)
		{
			IO.println(name+" is Eligible for Loan...");
		}
		else
		{
			IO.println(name+" is Not Eligible for Loan...");
		}
		
	}
}



/*
 * Develop a scenario based program by using Functional Interface Function<T, R> to calculate loan eligibility score of a customer and decide eligibility.

Create one record called LoanApplicant.
Components:

name : String

monthlyIncome : Double

creditScore : Integer

age : Integer

existingLoans : Integer

Method:

Method Name : calculateEligibilityScore()
Parameter : No parameter
Return Type : Integer
Access Modifier : public

Logic Requirement:

Inside this method, by using Function<LoanApplicant, Integer>, calculate Eligibility Score based on below rules:

Monthly Income:

≥ 60000 → +30 points

40000 – 59999 → +20 points

< 40000 → +10 points

Credit Score:

≥ 750 → +30 points

650 – 749 → +20 points

< 650 → +5 points

Age:

25 – 55 → +20 points

Otherwise → +10 points

Existing Loans:

0 → +20 points

1–2 → +10 points

2 → +0 points

👉 Total score = 100

Eligibility Rule:

If Eligibility Score ≥ 70 → Customer is Eligible for Loan

Else → Not Eligible

ELC Class:

Create an ELC class named LoanEligibilityWithFunction.

Use IO class to read input

Create object of LoanApplicant

Call calculateEligibilityScore() method

Display:

Eligibility Score

Loan Eligibility Status

Sample Test Case:
Enter Customer Name: Ramesh
Enter Monthly Income: 65000
Enter Credit Score: 720
Enter Age: 30
Enter Existing Loans: 1

Eligibility Score: 80
Ramesh is Eligible for Loan...
 */



















