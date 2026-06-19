package com.functional_interface;

import java.util.function.Function;

record Customer2(String name, Double monthlyIncome, Integer creditScore, Integer age, Integer existingLoans, String employmentType)
{

	public String evaluateLoanRisk()
	{
		Function<Customer2, String> RiskCategory = (risk) ->
		{
			int score=0;
			//Monthly Income
			if(risk.monthlyIncome()>=80000)
			{
				score+=30;
			}
			else if(risk.monthlyIncome()>50000 && risk.monthlyIncome()<=79999)
			{
				score+=20;
			}
			else
			{
				score+=10;
			}
			
			//Credit Score
			if(risk.creditScore()>=780)
			{
				score+=30;
			}
			else if(risk.creditScore()>680 && risk.creditScore()<=779)
			{
				score+=20;
			}
			else
			{
				score+=5;
			}
			
			//Age Score
			if(risk.age()>25 && risk.age()<55)
			{
				score+=20;
			}
			else
			{
				score+=10;
			}
			
			//Existing Loans
			if(risk.existingLoans()==0)
			{
				score+=20;
			}
			else if(risk.existingLoans()>=1 && risk.existingLoans()<=2)
			{
				score+=10;
			}
			else
			{
				score+=0;
			}
			
			if(risk.employmentType().equalsIgnoreCase("Government"))
			{
				 score+=10;
			}
			if(risk.employmentType().equalsIgnoreCase("Self-Employed") && risk.creditScore()<700)
			{
				 score-=10;
			}
			if(score>=90)
			{
				return "LOW RISK";
			}
			else if(score>70 && score<=89)
			{
				return "MEDIUM RISK";
			}
			else
			{
				return "HIGH RISK";
			}
		};
		return RiskCategory.apply(this);
	}
}

public class LoanRiskAssessmentAppFunction
{
	public static void main(String[] args) 
	{
		String name = IO.readln("Enter Name : ");
		double income = Double.parseDouble(IO.readln("Enter Monthly Income : "));
		int creditScore = Integer.parseInt(IO.readln("Enter Credit Score : "));
		int age = Integer.parseInt(IO.readln("Enter Age : "));
		int loan = Integer.parseInt(IO.readln("Enter Existing Loans : "));
		
		String type = IO.readln("Enter Employment Type : ");
		
		Customer2 cust = new Customer2(name, income, creditScore, age, loan, type);
		
		String ri = cust.evaluateLoanRisk();
		
		IO.println();
		IO.println("Customer Name : "+name);
		IO.println("Loan Risk Category : "+ri);
	}
	
}


/*
 * Develop a scenario based program using Functional Interface Function<T, R> to calculate loan risk category of a customer.

Create one record called Customer.
Components:

name : String

monthlyIncome : Double

creditScore : Integer

age : Integer

existingLoans : Integer

employmentType : String (Private / Government / Self-Employed)

Method:

Method Name : evaluateLoanRisk()
Parameter : No parameter
Return Type : String
Access Modifier : public

Functional Requirement:

Inside this method, by using Function<Customer, String>, calculate the Loan Risk Category using the following rules:

🔹 Scoring Rules:
1. Income Score

≥ 80000 → +30 points

50000 – 79999 → +20 points

< 50000 → +10 points

2. Credit Score

≥ 780 → +30 points

680 – 779 → +20 points

< 680 → +5 points

3. Age Score

25 – 55 → +20 points

Otherwise → +10 points

4. Existing Loans

0 → +20 points

1–2 → +10 points

2 → +0 points

🔹 Special Rule (Complex Logic):

If employmentType is "Government"
👉 Add +10 bonus points

If employmentType is "Self-Employed" AND creditScore < 700
👉 Deduct 10 points

🔹 Risk Classification:
Total Score	Risk Category
≥ 90	LOW RISK
70 – 89	MEDIUM RISK
< 70	HIGH RISK
ELC Class:

Create an ELC class named LoanRiskAssessmentApp.

Take input using IO class

Create Customer object

Call evaluateLoanRisk()

Display:

Customer Name

Total Score

Risk Category

Sample Test Case:
Enter Name: Karan
Enter Monthly Income: 85000
Enter Credit Score: 760
Enter Age: 32
Enter Existing Loans: 1
Enter Employment Type: Government

Risk Category: LOW RISK
 */

















