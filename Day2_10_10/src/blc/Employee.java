package blc;
//BLC
public class Employee 
{
	 int employeeId;
	String employeeName;
	double employeeSalary;
	
	public void setemployeeData(int eid, String ename, double esalary)
	{
		employeeId = eid;
		employeeName = ename;
		employeeSalary = esalary;
	}
	
	public void getEmployeeData()
	{
		System.out.println("Employee ID : "+employeeId);
		System.out.println("Employee name : "+employeeName);
		System.out.println("Employee salary : "+employeeSalary);
	}

}
