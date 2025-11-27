import java.util.Scanner;

class Employee
{
	int id;
	String empName;
	double salary;
	
	public Employee(String empName, int id, double salary)
	{
		this.empName = empName;
		this.id = id;
		this.salary = salary;
	}
	
	public void display()
	{
		System.out.println("Employee Name is :"+empName);
		System.out.println("Employee ID is :"+id);
		System.out.println("Employee Salary is :"+salary);
		System.out.println();
	}
}



public class CreateEmployeeArray 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println();
		System.out.println("Enter how many data :");
		int n = Integer.parseInt(sc.nextLine());
		Employee[] empArr = new Employee[n];
		
		System.out.println("Enter details Of 4 Employee :");
		
		for(int i=0; i<empArr.length; i++)
		{
			System.out.println("\nEnter Details for Employee "+(i+1)+":");
			System.out.println("Enter Employee ID :");
			int id = sc.nextInt();
			sc.nextLine();
			
		    System.out.print("Enter employee Name :");
	      	String name = sc.nextLine();
	      	
		    System.out.print("Enter Employee Salary :");
		    double salary = sc.nextDouble();
		    System.out.println();
		    empArr[i] = new Employee(name, id, salary);
		}
		
		for(int i=0; i<empArr.length; i++)
		{
			empArr[i].display();
			System.out.println();
		}
		sc.close();
	}
}
