package com.functional_interface;

import java.util.function.Consumer;
import java.util.function.Predicate;

record Citizen(String name, Integer age, String nationality, Boolean hasVoterId)
{
	public boolean checkVotingEligibility()
	{
		Predicate<Citizen> voteEligible = (c) -> c.age()>=18 && c.nationality().equalsIgnoreCase("Indian") && c.hasVoterId();
		return voteEligible.test(this)?true:false;
	}
} 



public class VotingEligibilityWithPredicateConsumer 
{
	public static void main(String[] args) 
	{
		String name = IO.readln("Enter name : ");
		int age = Integer.parseInt(IO.readln("Enter age : "));
		String nationality = IO.readln("Enter Nationality : ");
		boolean hasVoterId = Boolean.parseBoolean(IO.readln("Do you have Voter ID (True/false)"));
		
		Citizen citi = new Citizen(name, age, nationality, hasVoterId);
		citi.checkVotingEligibility();
		
		Consumer<Citizen> display = (c1) ->
		{
			if(c1.checkVotingEligibility())
			{
				IO.println(name+" is Eligible for Voting...");
			}
			else
			{
				IO.println(name+" is not  Eligible for Voting...");
			}
		};
		display.accept(citi);
		
	}
}


/*
 * Create one record called Citizen.
Components :

name : String

age : Integer

nationality : String

hasVoterId : Boolean

🔹 Method :
1) Method Name : checkVotingEligibility()

Parameter : No parameter

Return Type : boolean

Access Modifier : public

Method Description :

In this method, by using Predicate<Citizen>, verify whether a citizen is eligible for voting or not using the following criteria :

a) Age must be >= 18
b) Nationality must be "Indian"
c) Citizen must have Voter ID

➡️ Use Logical AND (&&) operator to verify all conditions and return true / false.

🔹 ELC Class :

Create an ELC class VotingEligibilityWithPredicateConsumer with main() method.

Responsibilities :

Use IO class to take input from user

Create object of Citizen

Call checkVotingEligibility() method

Use Consumer<Citizen> to display eligibility message

🧪 Test Cases
Test Case 1 :
Enter Citizen Name: Rohit
Enter Age: 17
Enter Nationality: Indian
Do you have Voter ID (true/false): true
Rohit is NOT Eligible for Voting...

Test Case 2 :
Enter Citizen Name: Rohit
Enter Age: 25
Enter Nationality: American
Do you have Voter ID (true/false): true
Rohit is NOT Eligible for Voting...

Test Case 3 :
Enter Citizen Name: Rohit
Enter Age: 30
Enter Nationality: Indian
Do you have Voter ID (true/false): false
Rohit is NOT Eligible for Voting...

Test Case 4 :
Enter Citizen Name: Rohit
Enter Age: 28
Enter Nationality: Indian
Do you have Voter ID (true/false): true
Rohit is Eligible for Voting...
 */







