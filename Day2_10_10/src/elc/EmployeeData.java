package elc;
//ELC
import java.util.Scanner;

import blc.Employee;

public class EmployeeData 
{

	public static void main(String[] args) 
	{
		Employee anuj = new Employee();
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter employee id : ");
		int id = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter employee name : ");
		String name  = sc.nextLine();
		
		System.out.print("Enter employee salary : ");
		double salary = Double.parseDouble(sc.nextLine());
		
		anuj.setemployeeData(id, name, salary);
		anuj.getEmployeeData();
		
		sc.close();
	}

}
