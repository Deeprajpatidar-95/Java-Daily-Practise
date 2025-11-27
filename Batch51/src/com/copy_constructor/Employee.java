package com.copy_constructor;

public class Employee 
{
	private int employeeId;
	private String employeeName;
	
	public Employee(int employeeId, String employeeName)
	{
		this.employeeId = employeeId;
		this.employeeName = employeeName;
	}
	public void setEmployeeId(int employeeId)
	{
		this.employeeId = employeeId;
	}
	public int getEmployeeId()
	{
		return employeeId;
	}
	public void setEmployeeName(String employeeName)
	{
		this.employeeName = employeeName;
	}
	public String getEmployeeName()
	{
		return employeeName;
    }
	
	public String toString()
	{
		return "Employee[Employee Name :"+employeeName+", Employee ID :"+employeeId+"]";
	}
}
