package com.copy_constructor;

public class ManagerEmployee 
{
	private int managerId;
	private String managerName;
	
	public ManagerEmployee(Employee emp)
	{
		this.managerId = emp.getEmployeeId();
		this.managerName = emp.getEmployeeName();
	}
	
	public void setManagerId(int managerId)
	{
		this.managerId = managerId;
	}
	public int getManagerId()
	{
		return managerId;
	}
	public void setManagerName(String managerName)
	{
		this.managerName = managerName;
	}
	public String getManagerName()
	{
		return managerName;
	}
	
	public String toString() 
	{
		return "Manager [Manager Name :"+managerName+", Manager ID :"+managerId+"]";
	}
}
