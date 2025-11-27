package elc;

import java.util.Scanner;

import blc.Employee;

public class EmployeeData 
{

	public static void main(String[] args) 
	{
		Employee e1 = new Employee();
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter first name :");
		String fname = sc.nextLine();
		
		System.out.print("Enter Last name :");
		String lname = sc.nextLine();
		
		System.out.print("Enter Empployee ID :");
		int id = Integer.parseInt(sc.nextLine());
		
		System.out.print("Emplyee salary :");
		double salary = Double.parseDouble(sc.nextLine());
		
		System.out.print("Enter the project value you can develop :");
		int numproject = Integer.parseInt(sc.nextLine());
		
		e1.setEmployeeData(fname, lname, id, salary, numproject);
		e1.calculateSalary();
		e1.getEmployeeData();
		sc.close();
	}

}
