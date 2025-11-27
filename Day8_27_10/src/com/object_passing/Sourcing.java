package com.object_passing;

public class Sourcing
{
	private int sourceId;
	private String sourceName;
	private double basicSalary;
	private double HRAPer;
	private double DAPer; 
	private int enrollmentTarget;
	private int enrollmentReached;
	private double perkPerEnrollment;
	
	
	public Sourcing(int sourceId, String sourceName, double basicSalary, double hRAPer, double dAPer,
			int enrollmentTarget, int enrollmentReached, double perkPerEnrollment) 
	{
		super();
		this.sourceId = sourceId;
		this.sourceName = sourceName;
		this.basicSalary = basicSalary;
		this.HRAPer = hRAPer;
		this.DAPer = dAPer;
		this.enrollmentTarget = enrollmentTarget;
		this.enrollmentReached = enrollmentReached;
		this.perkPerEnrollment = perkPerEnrollment;
	}


	public int getSourceId() {
		return sourceId;
	}


	public void setSourceId(int sourceId) {
		this.sourceId = sourceId;
	}


	public String getSourceName() {
		return sourceName;
	}


	public void setSourceName(String sourceName) {
		this.sourceName = sourceName;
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


	public int getEnrollmentTarget() {
		return enrollmentTarget;
	}


	public void setEnrollmentTarget(int enrollmentTarget) {
		this.enrollmentTarget = enrollmentTarget;
	}


	public int getEnrollmentReached() {
		return enrollmentReached;
	}


	public void setEnrollmentReached(int enrollmentReached) {
		this.enrollmentReached = enrollmentReached;
	}


	public double getPerkPerEnrollment() {
		return perkPerEnrollment;
	}


	public void setPerkPerEnrollment(double perkPerEnrollment) {
		this.perkPerEnrollment = perkPerEnrollment;
	}
	
	
	public double calculateGrossSalary() 
	{
		double percentage = ((double)enrollmentReached/enrollmentTarget)*100;
		return basicSalary+HRAPer+DAPer+(percentage*perkPerEnrollment);
	}
	
	public void display()
	{
		System.out.println("Source ID :"+sourceId);
		System.out.println("Source Name :"+sourceName);
		System.out.println("Source Salary :"+basicSalary);
		System.out.println("HRAPer is :"+HRAPer);
		System.out.println("DAAPer is :"+DAPer);
		System.out.println("Enrollment Target :"+enrollmentTarget);
		System.out.println("Enrollment Reached :"+enrollmentReached);
		System.out.println("Perk Per Enrollment  :"+perkPerEnrollment);

	}
}

