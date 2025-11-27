package blc;

public class Employee 
{
	String firstName;
	String lastName;
	int employeeId;
	double employeeSalary;
	int noOfProject;
	
	
	public void setEmployeeData(String fname, String lname, int id, double salary, int numproject)
	{
		firstName = fname;
		lastName = lname;
		employeeId = id; 
		employeeSalary = salary;
		noOfProject = numproject;
	}
	
	public void getEmployeeData()
	{
		System.out.println("Employee First name is :"+firstName);
		System.out.println("Employee Last name is :"+lastName);
		System.out.println("Employee Id is :"+employeeId);
		System.out.println("Employee Salary is :"+employeeSalary);
		System.out.println("Employee project is :"+noOfProject);
	}
	
	public void calculateSalary()
	{
		if(noOfProject >=1 && noOfProject<5)
		{
			employeeSalary = employeeSalary+0;
		}
		else if(noOfProject >=5 && noOfProject<=10)
		{
			employeeSalary = employeeSalary+5000;
		}
		else if(noOfProject>10 && noOfProject<=20)
		{
			employeeSalary = employeeSalary+10000;
		}
		else
		{
			employeeSalary = employeeSalary+15000;
		}
	}
}
