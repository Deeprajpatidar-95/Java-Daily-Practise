package elc;

import java.util.Scanner;

import blc.Student;

public class StudentDemo 
{

	public static void main(String[] args) 
	{
		Student s1 = new Student();
		Scanner sc  = new Scanner(System.in);
		System.out.print("Enter student ID :");
		int id = Integer.parseInt(sc.nextLine());
		
		System.out.println("Enter student name :");
		String name = sc.nextLine();
		
		System.out.println("Student marks :");
		int marks = Integer.parseInt(sc.nextLine());
		
		s1.setStudentData(id, name, marks);
		s1.calculateGrade();
		System.out.println(s1.displayData());
		sc.close();
	}

}
