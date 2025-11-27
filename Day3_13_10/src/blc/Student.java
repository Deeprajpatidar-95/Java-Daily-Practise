package blc;

public class Student 
{
	int studentId;
	String studentName;
	int studentMarks;
	char studentGrade;
	
	public void setStudentData(int id, String name, int marks)
	{
		studentId = id;
		studentName = name;
		studentMarks = marks;
	}
	
	public String displayData()
	{
		return "[name = "+studentName+", student id is ="+studentId+", marks ="+studentMarks+", grade = "+studentGrade+"]";
	}
	
	

	 //1st Way
	public void calculateGrade()
	{
		studentGrade = switch(studentMarks)
				{
		         case 91, 92, 93, 94, 95, 96, 97, 99, 100 -> 'A'; 
		         case 81, 82, 83, 84, 85, 86, 87, 88, 89 ,90 -> 'B';
		         case 71, 72, 73, 74, 75, 76, 77, 78, 79, 80 -> 'C';
		         case 61, 62, 63, 64, 65, 66, 67, 68, 69, 70 -> 'D';
		         default -> '\u0001';
				};
	}
	
//	2nd Way
	
//	public void calculateGrade()
//	{
//		if(studentMarks>90)
//		{
//			studentGrade='A';
//		}
//		else if(studentMarks>=81 && studentMarks<=90)
//		{
//			studentGrade='B';
//		}
//		else if(studentMarks>=71 && studentMarks<=80)
//		{
//			studentGrade='C';
//		}
//		else if(studentMarks>=70 && studentMarks<=61)
//		{
//			studentGrade='D';
//		}
//		else
//		{
//			studentGrade = 'E';
//		}
//	}
}
