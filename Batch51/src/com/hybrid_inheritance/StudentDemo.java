package com.hybrid_inheritance;

class Collage 
{
	protected String clgName;
	protected String department;
	
	Collage() 
	{
		super();
	}
	
	public Collage(String clgName, String department) 
	{
		super();
		this.clgName = clgName;
		this.department = department;
	}
}

class  Student extends Collage
{
	protected int id;
	protected String name;
	protected String address;
	
	Student () 
	{
		super();
	}
	public Student(String clgName, String department, int id, String name, String address)
	{
		super(clgName, department);
		this.id = id;
		this.name = name;
		this.address = address;
		
	}	
}

class Branch extends Student
{
	protected String branch;

	public Branch(String branch) 
	{
		super();
		this.branch = branch;
	}

	@Override
	public String toString() 
	{
		return "Branch [branch=" + branch + "]";
	}
	
	
}

class Section extends Student
{
	protected String section;

	public Section(String clgName, String department, int id, String name, String address, String section)
	{
		super(clgName, department, id, name, address);
		this.section = section;
	}

	@Override
	public String toString()
	{
		return "Section [id=" + id + ", name=" + name + ", address=" + address + ", clgName=" + clgName
				+ ", department=" + department + ", section=" + section + "]";
	}
	
	
}

public class StudentDemo 
{
	public static void main(String[] args) 
	{
		Section s1 = new Section("Vikrant", "It", 101, "Deep", "KGN", "A");
		System.out.println(s1);
		
		Branch b1 = new Branch("CSE");
		System.out.println(b1);
	}
}













