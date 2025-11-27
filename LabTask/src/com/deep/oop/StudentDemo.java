package com.deep.oop;
//ELC 
public class StudentDemo 
{
	public static void main(String[] args) 
	{
		Student raj = new Student();
		raj.name = "Deepraj patidar";
		raj.height = 5.4;
		raj.rollNumer = 101;
		
		
		raj.talk();
		raj.writeExam();
		
		System.out.println("--------------------------------------------------------");
		
		Student Simu = new Student();
		Simu.name = "Simu patidar";
		Simu.height = 5.2;
		Simu.rollNumer = 102;
		
		
		Simu.talk();
		Simu.writeExam();
	}
}
