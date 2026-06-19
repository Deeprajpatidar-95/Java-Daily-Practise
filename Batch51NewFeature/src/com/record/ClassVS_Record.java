package com.record;

public class ClassVS_Record 
{
	public static void main(String[] args) 
	{
		EmployeeClass ec1 = new EmployeeClass(111, "Scott");
		IO.println(ec1);
		
		EmployeeClass ec2 = new EmployeeClass(111, "Scott");
		
		IO.println(ec1.equals(ec2));
		
		IO.println(ec1.hashCode() +": "+ec2.hashCode());
		IO.println(ec1.getId() +": "+ec1.getName());
		
		IO.println("----------------------------------------------------");
		
		EmployeeRecord rec1 = new EmployeeRecord(-999, "Deep");
		IO.println(rec1);
		
		EmployeeRecord rec2 = new EmployeeRecord(999, "Deep");
		
		IO.println(rec1.equals(rec2));
		IO.println(rec1.hashCode() +" : "+rec2.hashCode());
		IO.println(rec1.id() +" : "+rec1.name());
	}
}
