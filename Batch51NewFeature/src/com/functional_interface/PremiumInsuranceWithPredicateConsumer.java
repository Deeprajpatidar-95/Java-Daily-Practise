package com.functional_interface;

import java.util.function.Consumer;
import java.util.function.Predicate;

record InsuranceCustomer(String name, Integer age, Double annualIncome, Integer creditScore, Integer exitingPolicies, Boolean healthIssues, String vehicleType)
{
	public boolean checkPremiumEligibility()
	{
		Predicate<InsuranceCustomer> isEligible = (cust) -> cust.age() >= 25 && cust.age() <= 60 && cust.annualIncome() >= 800000 && cust.creditScore( )> 750 && cust.exitingPolicies() <= 2 && cust.healthIssues() == false && (cust.vehicleType().equalsIgnoreCase("Car")||cust.vehicleType().equalsIgnoreCase("Bike"));
		return isEligible.test(this);
	}
}

public class PremiumInsuranceWithPredicateConsumer
{	
	public static void main(String[] args) 
	{
		String name = IO.readln("Enter Customer Name : ");
		int age = Integer.parseInt(IO.readln("Enter Age : "));
		double annualIncome = Double.parseDouble(IO.readln("Enter Annual Income : "));
		int creditScore = Integer.parseInt(IO.readln("Enter Credit Score : "));
		int exitingPolicies = Integer.parseInt(IO.readln("Enter Existing Policies : "));
		boolean healthIssues = Boolean.parseBoolean(IO.readln("Do you have major health issues (true/false) : "));
		String vehicleType = IO.readln("Enter Vehicle Type (Car/Bike/None) : ");
		
		InsuranceCustomer customer = new InsuranceCustomer(name, age, annualIncome, creditScore, exitingPolicies, healthIssues, vehicleType);
		
		Consumer<InsuranceCustomer> display = (c) ->
		{
			if(c.checkPremiumEligibility())
			{
				IO.println(name+" is Eligible for Premium Multi-Policy Insurance");
			}
			else
			{
				IO.println(name+" is Not Eligible for Premium Multi-Policy Insurance");
			}
		};
		display.accept(customer);
	}
}


/*
 * Develop a scenario-based program using Predicate + Consumer to check whether a Customer is eligible for Premium Multi-Policy Insurance.
Create one record called InsuranceCustomer.
Components :

name : String

age : Integer

annualIncome : Double

creditScore : Integer

existingPolicies : Integer (number of current insurance policies)

healthIssues : Boolean

vehicleType : String (Car, Bike, None)

Method :

1) Method Name : checkPremiumEligibility()

Parameter : No parameter

Return Type : boolean

Access Modifier : public

Logic using Predicate:

Age must be >= 25 and <= 60

Annual Income must be >= 800,000

Credit Score must be > 750

Existing Policies must be <= 2

Customer must have no major health issues (healthIssues == false)

Vehicle type must be Car or Bike

ELC Class :

Create an ELC class PremiumInsuranceWithPredicateConsumer with main() method.

Responsibilities:

Take input using IO (Scanner)

Create object of InsuranceCustomer

Use Predicate<InsuranceCustomer> to check eligibility

Use Consumer<InsuranceCustomer> to display whether eligible or not

🧪 Test Cases
Test Case 1 :
Enter Customer Name: Rahul
Enter Age: 35
Enter Annual Income: 1000000
Enter Credit Score: 780
Enter Existing Policies: 1
Do you have major health issues (true/false): false
Enter Vehicle Type (Car/Bike/None): Car
Rahul is Eligible for Premium Multi-Policy Insurance

Test Case 2 :
Enter Customer Name: Rahul
Enter Age: 24
Enter Annual Income: 1000000
Enter Credit Score: 780
Enter Existing Policies: 1
Do you have major health issues (true/false): false
Enter Vehicle Type (Car/Bike/None): Car
Rahul is NOT Eligible for Premium Multi-Policy Insurance
 */





















