package com.object_passing;

public class Trainer
{
	private int trainerId;
	private String trainerName;
	private double basicSalary;
	private double HRAPer;
	private double DAPer;
	private int batchCount;
	private double perkPerBatch;
	
	
	public Trainer(int trainerId, String trainerName, double basicSalary, double hRAPer, double dAPer, int batchCount,
			double perkPerBatch)
	{
		super();
		this.trainerId = trainerId;
		this.trainerName = trainerName;
		this.basicSalary = basicSalary;
		this.HRAPer = hRAPer;
		this.DAPer = dAPer;
		this.batchCount = batchCount;
		this.perkPerBatch = perkPerBatch;
	}


	public int getTrainerId() {
		return trainerId;
	}


	public void setTrainerId(int trainerId) {
		this.trainerId = trainerId;
	}


	public String getTrainerName() {
		return trainerName;
	}


	public void setTrainerName(String trainerName) {
		this.trainerName = trainerName;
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


	public int getBatchCount() {
		return batchCount;
	}


	public void setBatchCount(int batchCount) {
		this.batchCount = batchCount;
	}


	public double getPerkPerBatch() {
		return perkPerBatch;
	}


	public void setPerkPerBatch(double perkPerBatch) {
		this.perkPerBatch = perkPerBatch;
	}
	
	public double calculateGrossSalary()
	{
		return basicSalary+HRAPer+DAPer+(batchCount*perkPerBatch);
	}
	
	public void display()
	{
		System.out.println("Trainer ID :"+trainerId);
		System.out.println("Trainer Name :"+trainerName);
		System.out.println("Trainer Salary :"+basicSalary);
		System.out.println("HRAPer is :"+HRAPer);
		System.out.println("DAAPer is :"+DAPer);
		System.out.println("Batch Count : "+batchCount);
		System.out.println("Perk Per Batch : "+perkPerBatch);
	}
}

