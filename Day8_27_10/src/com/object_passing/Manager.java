package com.object_passing;

public class Manager
{
	private int managerId;
	private String managerName;
	private double basicSalary;
	private double HRAPer;
	private double DAPer;
	private double projectAllowance;
	
	public Manager(int managerId, String managerName, double basicSalary, double hRAPer, double dAPer, double projectAllowance) 
	{
		super();
		this.managerId = managerId;
		this.managerName = managerName;
		this.basicSalary = basicSalary;
		this.HRAPer = hRAPer;
		this.DAPer = dAPer;
		this.projectAllowance = projectAllowance;
	}

	public int getManagerId() {
		return managerId;
	}

	public void setManagerId(int managerId) {
		this.managerId = managerId;
	}

	public String getManagerName() {
		return managerName;
	}

	public void setManagerName(String managerName) {
		this.managerName = managerName;
	}

	public double getBasicSalary() {
		return basicSalary;
	}

	public void setBasicSalary(double basicSalary) {
		this.basicSalary = basicSalary;
	}

	public double getHRAPer() {
		return HRAPer;
	}

	public void setHRAPer(double hRAPer) {
		HRAPer = hRAPer;
	}

	public double getDAPer() {
		return DAPer;
	}

	public void setDAPer(double dAPer) {
		DAPer = dAPer;
	}

	public double getProjectAllowance() {
		return projectAllowance;
	}

	public void setProjectAllowance(double projectAllowance) {
		this.projectAllowance = projectAllowance;
	}
	
	public double  calculateGrossSalary()
	{
		return basicSalary+HRAPer+DAPer+projectAllowance;
	}
	
	public void display() 
	{
		System.out.println("Manage ID :"+managerId);
		System.out.println("Manager Name :"+managerName);
		System.out.println("Manager Salary :"+basicSalary);
		System.out.println("HRAPer is :"+HRAPer);
		System.out.println("DAAPer is :"+DAPer);
		System.out.println("Project Allowance :"+projectAllowance);
	}
}