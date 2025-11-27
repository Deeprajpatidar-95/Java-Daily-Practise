package com.object_passing;

public class TaxUtil 
{
	
	public double calculateTax(Employee e)
	{	
		//double total;
		if(e.calculateGrossSalary()>50000)
		{
			return e.calculateGrossSalary()+((e.calculateGrossSalary()*20/100));
		}
		else 
		{
			return e.calculateGrossSalary()+((e.calculateGrossSalary()*5/100));
		}
		//return total;
	}
	
	public double calculateTax(Manager m)
	{
		double total;
		if(m.calculateGrossSalary()>50000)
		{
			total= m.calculateGrossSalary()+(m.calculateGrossSalary()*20/100);
		}
		else 
		{
			total= m.calculateGrossSalary()+(m.calculateGrossSalary()*5/100);
		}
		return total;
	}
	
	public double calculateTax(Trainer t)
	{
		double total;
		if(t.calculateGrossSalary()>50000)
		{
			total= t.calculateGrossSalary()+(t.calculateGrossSalary()*20/100);
		}
		else 
		{
			total= t.calculateGrossSalary()+(t.calculateGrossSalary()*5/100);
		}
		return total;
	}
	
	public double calculateTax(Sourcing s)
	{
		double total;
		if(s.calculateGrossSalary()>50000)
		{
			total= s.calculateGrossSalary()+(s.calculateGrossSalary()*20/100);
		}
		else 
		{
			total= s.calculateGrossSalary()+(s.calculateGrossSalary()*5/100);
		}
		return total;
	}
		
}
	