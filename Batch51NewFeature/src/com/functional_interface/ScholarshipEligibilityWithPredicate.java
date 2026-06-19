package com.functional_interface;

import java.util.function.Predicate;

record Student(String name, Double percentage, Double familyIncome, Integer age)
{
	public boolean checkScholarshipEligibility()
	{
		Predicate<Student> isEligible = (stu) -> stu.percentage()>75 && stu.familyIncome()<30000 && stu.age()>17;
		return  isEligible.test(this)?true:false;
	}
}

public class ScholarshipEligibilityWithPredicate 
{
	public static void main(String[] args) 
	{
		String name = IO.readln("Enter Student Name : ");
		double percentage = Double.parseDouble(IO.readln("Enter Percentage : "));
		double familyIncome = Double.parseDouble(IO.readln("Enter Family Income : "));
		int age = Integer.parseInt(IO.readln("Enter age : "));
		
		Student s = new Student(name,percentage,familyIncome,age);
		if(s.checkScholarshipEligibility())
		{
			IO.println(name+" is Eligible for Scholarship...");
		}
		else
		{
			IO.println(name+" is Not Eligible for Scholarship...");
		}
	}
}



/*
 * Develop a scenario based program by using Functional Interface to check whether a Student is eligible for Scholarship or not.
Create one record called Student.
Components :

name : String

percentage : Double

familyIncome : Double

age : Integer

Method :

1) Method Name : checkScholarshipEligibility()
Parameter : No parameter
Return Type : boolean
Access Modifier : public

Method Description :

In this method, by using Predicate<Student>, verify whether a student is eligible for scholarship or not using the following criteria:

a) Student percentage should be > 75
b) Family income should be < 300000
c) Age must be > 17

➡️ Use Logical AND (&&) operator to verify all criteria and return true / false.

ELC Class :

Create an ELC class ScholarshipEligibilityWithPredicate with main() method.

With the help of IO class, take input from user

Create object of Student record

Check whether student is eligible for scholarship or not

Display appropriate message

🧪 Test Cases
Test Case 1 :
Enter Student Name: Aman
Enter Percentage: 82
Enter Family Income: 450000
Enter Age: 19
Aman is NOT Eligible for Scholarship...

Test Case 2 :
Enter Student Name: Aman
Enter Percentage: 65
Enter Family Income: 200000
Enter Age: 20
Aman is NOT Eligible for Scholarship...

Test Case 3 :
Enter Student Name: Aman
Enter Percentage: 85
Enter Family Income: 250000
Enter Age: 16
Aman is NOT Eligible for Scholarship...

Test Case 4 :
Enter Student Name: Aman
Enter Percentage: 88
Enter Family Income: 180000
Enter Age: 21
Aman is Eligible for Scholarship...
 */






















