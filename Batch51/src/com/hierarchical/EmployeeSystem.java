package com.hierarchical;

import java.util.Scanner;

class Employee
{
	protected int empId;
	protected String empName;
	protected double salary;
	
	Employee(int empId, String empName, double salary)
	{
		if(empId<=0)
		{
			System.err.println("Invalid Employee id :");
			System.exit(0);
		}
		if(empName.isBlank() || empName.isEmpty())
		{
			System.err.println("Employee name can't be null");
			System.exit(0);
		}
		
		if(salary<=0)
		{
			System.err.println("Salary can't be 0 or negative");
			System.exit(0);
		}
		this.empId = empId;
		this.empName = empName;
		this.salary = salary;
	}	
}

class PermanentEmployee extends Employee
{
	protected double provideFund;
	
	PermanentEmployee(int empId, String empName, double salary)
	{
		super(empId, empName, salary);
	}
	
	public double getProvidentFund()
	{
		return super.salary*12/100;
	}

	@Override
	public String toString() 
	{
		return "PermanentEmployee [empId=" + empId + ", empName=" + empName + ", salary=" + salary + " getProvidentFund()=" + getProvidentFund()+ "]";
	}
	
	public void netSalary()
	{
		System.out.println("Net Salary is :"+(this.salary+this.getProvidentFund()));
	}
}

class ContractEmployee extends Employee
{
	protected int contractDuration;
	
	ContractEmployee(int empId, String empName, double salary, int contractDuration)
	{
		super(empId, empName, salary);
		this.contractDuration = contractDuration;
	}

	@Override
	public String toString() 
	{
		return "ContractEmployee [empId=" + empId + ", empName=" + empName + ", salary=" + salary
				+ ", contractDuration=" + contractDuration + "]";
	}	
}

public class EmployeeSystem {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter permanent Employee ID :");
		int id = Integer.parseInt(sc.nextLine());
		
		System.out.println("Enter permanent Employee Name :");
		String empName = sc.nextLine();
		
		System.out.println("Enter permanent Employee Salary :");
		double salary = Double.parseDouble(sc.nextLine());
		
		PermanentEmployee p = new PermanentEmployee(id, empName, salary);
		System.out.println(p);
		p.netSalary();
		
		System.out.println();
		System.out.println("Enter contract Employee ID :");
		int id1 = Integer.parseInt(sc.nextLine());
		
		System.out.println("Enter contract Employee Name :");
		String empName1 = sc.nextLine();
		
		System.out.println("Enter contract Employee Salary :");
		double salary1 = Double.parseDouble(sc.nextLine());
		
		System.out.println("Enter contract duration in year :");
		int contractDuration = Integer.parseInt(sc.nextLine());
		
		ContractEmployee c = new ContractEmployee(id1, empName1, salary1, contractDuration);
		System.out.println(c);
		sc.close();
	}

}

/*
 * Assignment :
 ------------
 Create a Program to Develop Hierarchical Inheritance for Employee Management System
  
 Here Employee is super class and it has two sub classes PermanentEmployee and ContractEmployee.
    
 We need to display the details of PermanentEmployee including provident fund and net Salary.
 
 We need to display the details of ContractEmployee including contract
 duration.
  
 Coding Requirements :
 ----------------------
 Create a BLC class called Employee.
   
 Attributes/ Properties [protected]
 employeeId - int
 employeeName - String
 employeeSalary - double
  
 
 Create a Parameterized constructor to initialize all fields.
 Create another BLC class PermanentEmployee which extends from Employee
 
 Attributes/ Properties [protected]
 providentfund - double
  
  
 Create a parameterized constructor to initialize super class properties only
  
 [Note : providentfund property will not initialize through constructor]
  
   
 Initialize providentfund manually, It must be 12% of the salary.
 
 Genarate toString() method to print all the properties of super class as well as sub class.
 [See the test cases for more details]
  
 Method :
 --------
 Method Name  :   netSalary()
 Modifier     :   public
 Argument     :   No argument
 return type  :   void
  
 This method should print netSalary i.e salary + providentfund
  
 Create another BLC class ContractEmployee which extends from Employee
  
 Attributes/ Properties [protected]
  
 contractDuration - int
  
 Create a parameterized constructor to initialized all fields (super class and sub class)
  
 Genarate toString() method to print all the properties of super class as well as sub class.
 [See the test cases for more details]
  
  
 Create an ELC class EmployeeSystem which contains main method.
  
 Create both sub class objects and print the result.
  
  
 Test Cases for Output :
 ------------------------
    Test Case 1 :
    -------------
    Enter permanent employee Id :101
	Enter permanent employee Name :Scott
	Enter permanent employee Salary :100000
	PermanentEmployee [empoyeeId=101, employeeName=Scott, employeeSalary=100000.0, providentfund=12000.0]
	Net Salary is :112000.0
	========================================
	Enter contract employee Id :102
	Enter contract employee Name :Smith
	Enter contract employee Salary :80000
	Enter contract duration in year :5
	ContractEmployee [empoyeeId=102, employeeName=Smith, employeeSalary=80000.0, contractDuration=5 years]

    
  
    Test Cases for Input Validation :
    ---------------------------------
    Test Cases 1:
    -------------
	Enter permanent employee Id :-90
	Enter permanent employee Name :Scott
	Enter permanent employee Salary :12000
	Invalid Employee Id
	
	Test Cases 2:
    -------------
    Enter permanent employee Id :101
	Enter permanent employee Name :
	Enter permanent employee Salary :6543
	Employee Name can't be null

    Test Cases 3 :
    ---------------
    Enter permanent employee Id :120
	Enter permanent employee Name :Alen
	Enter permanent employee Salary :-78908
	Salary can't be 0 or negative
 */
