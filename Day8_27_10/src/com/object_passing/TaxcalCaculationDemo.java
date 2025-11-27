package com.object_passing;

import java.util.Scanner;

public class TaxcalCaculationDemo {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Employee ID :");
		int employeeId = Integer.parseInt(sc.nextLine());
		System.out.print("Enter Employee Name:");
		String employeeName = sc.nextLine();
		System.out.print("Enter Employee BasicSalary :");
		double basicSalary = Double.parseDouble(sc.nextLine());
		System.out.print("Enter Employee HRAPer :");
		double HRAPer = Double.parseDouble(sc.nextLine());
		System.out.print("Enter Employee DAPer:");
		double DAPer = Double.parseDouble(sc.nextLine());
		
		System.out.println();
		Employee e1 = new Employee(employeeId, employeeName, basicSalary, HRAPer, DAPer);
		System.out.println(e1);
		TaxUtil tax1 = new TaxUtil();
		System.out.println("Total Salary After tax : "+tax1.calculateTax(e1));
		
		System.out.println();
		System.out.print("Enter Manager ID :");
		int managerId = Integer.parseInt(sc.nextLine());
		System.out.print("Enter Manager Name:");
		String managerName = sc.nextLine();
		System.out.print("Enter Manager BasicSalary :");
		double managerSalary = Double.parseDouble(sc.nextLine());
		System.out.print("Enter Manager HRAPer :");
		double managerHRAPer = Double.parseDouble(sc.nextLine());
		System.out.print("Enter Manager DAPer:");
		double managerDAPer = Double.parseDouble(sc.nextLine());
		System.out.print("Enter Manager ProjectAllowance :");
		double projectAllowance = Double.parseDouble(sc.nextLine());
		
		Manager m1 = new Manager(managerId, managerName, managerSalary, managerHRAPer, managerDAPer, projectAllowance);
		m1.display();
	    TaxUtil tax2 = new TaxUtil();
	    System.out.println("Total Salary After Tax :"+tax2.calculateTax(m1));
		System.out.println();
		
		System.out.print("Enter Trainer ID :");
		int trainerId = Integer.parseInt(sc.nextLine());
		System.out.print("Enter Trainer Name:");
		String trainerName = sc.nextLine();
		System.out.print("Enter Trainer BasicSalary :");
		double trainerSalary = Double.parseDouble(sc.nextLine());
		System.out.print("Enter Trainer HRAPer :");
		double trainerHRAPer = Double.parseDouble(sc.nextLine());
		System.out.print("Enter Trainer DAPer:");
		double trainerDAPer = Double.parseDouble(sc.nextLine());
		System.out.print("Enter Trainer BatchCount :");
		int batchCount = Integer.parseInt(sc.nextLine());
		System.out.println("Enter Perk Per Batch :");
		double perkPerBatch = Double.parseDouble(sc.nextLine());
		System.out.println();
		Trainer t1 = new Trainer(trainerId, trainerName, trainerSalary, trainerHRAPer, trainerDAPer, batchCount, perkPerBatch);
		t1.display();
		TaxUtil tax3 = new TaxUtil();
		System.out.println("Total Salary After Tax :"+tax3.calculateTax(t1));
		System.out.println();
		
		System.out.print("Enter Sourcing ID :");
		int sourcingId = Integer.parseInt(sc.nextLine());
		System.out.print("Enter Sourcing Name:");
		String sourcingName = sc.nextLine();
		System.out.print("Enter Sourcing BasicSalary :");
		double sourcingSalary = Double.parseDouble(sc.nextLine());
		System.out.print("Enter Sourcing HRAPer :");
		double sourcingHRAPer = Double.parseDouble(sc.nextLine());
		System.out.print("Enter Sourcing DAPer:");
		double sourcingDAPer = Double.parseDouble(sc.nextLine());
		System.out.println("Enter EnrollMent Target :");
		int enrollmentTarget = Integer.parseInt(sc.nextLine());
		System.out.println("Enter Enrollment Reached :");
		int enrollmentReached = Integer.parseInt(sc.nextLine());
		System.out.println("Enter Perk Per Enrollment :");
		double perkPerEnrollment = Double.parseDouble(sc.nextLine());
		System.out.println();
		Sourcing s1 = new Sourcing(sourcingId, sourcingName, sourcingSalary, sourcingHRAPer, sourcingDAPer, enrollmentTarget, enrollmentReached, perkPerEnrollment);
		s1.display();
		TaxUtil tax4 = new TaxUtil();
		System.out.println("Total Salary After Tax :"+tax4.calculateTax(s1));
		sc.close();
		
	}

}

/*
The payroll system of an organization involves calculating the gross salary of each type of employee and the tax applicable to each. 

Note : Take parameterized constructor to initialize all fields. 
        Attributes must be private for all the BLC classes.

Create the following BLC classes as described below.

Class Employee
Fields: employeeId: int, employeeName : String, basicSalary : double, HRAPer : double, DAPer : double

Public Method: calculateGrossSalary() - returns a double
Calculate the gross salary as : basicSalary +HRAPer +DAPer

Class Manager
Fields: managerId: int, managerName : String, basicSalary : double, HRAPer : double,DAPer : double, projectAllowance: double

public Method: calculateGrossSalary() - returns a double
Calculate the gross salary as : basicSalary +HRAPer +DAPer + projectAllowance

Class Trainer
Fields: trainerId: int, trainerName : String, basicSalary : double, HRAPer : double,DAPer : double, batchCount: int, perkPerBatch: double

public Method: calculateGrossSalary() - returns a double
Calculate the gross salary as : basicSalary +HRAPer +DAPer +(batchCount * perkPerBatch)

Class Sourcing
Fields: sourceId: int, sourcaName : String, basicSalary : double, HRAPer : double,DAPer : double, enrollmentTarget: int, enrollmentReached: int, perkPerEnrollment: double
Public Method: calculateGrossSalary() - returns a double

Calculate the gross salary as : basicSalary +HRAPer +DAPer +(((enrollmentReached/enrollmentTarget)*100)*perkPerEnrollment)


Class TaxUtil
Fields: None
Public Methods:
calculateTax(Employee e) - returns a double
calculateTax(Manager m) - returns a double
calculateTax(Trainer t) - returns a double
calculateTax(Sourcing s) - returns a double

Tax Calculation Logic: If gross salary is greater than 50000 tax is 20% else, tax is 5%.

An ELC class TaxCalculation is given to you with the main Method. Use this class to test your solution.
 */
















