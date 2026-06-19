package com.interface_demo;

abstract class Course
{
	private String title;
	private double price;
	private String category;
	
	public Course(String title, double price, String category)
	{
		super();
		this.title = title;
		this.price = price;
		this.category = category;
	}
	
	public abstract void applyDiscount(double percentage);
	public abstract double calculateCertificateFee();

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Course [title=" + title + ", price=" + price + ", category=" + category + "]";
	}
}

class LiveCourse extends Course
{
	private String meetingLink;
	private double hours;
	
	public LiveCourse(String title, double price, String category) 
	{
		super(title, price, category);
		this.meetingLink = meetingLink;
		this.hours = hours;
	}
	
	double total;
	double update;
	public void applyDiscount(double percentage)
	{
		total = getPrice()*percentage/100;
		update = getPrice()-total;
		
		IO.println("Discount applied :"+total);
		IO.println("New Price :"+update);
	}
	
	public double calculateCertificateFee()
	{
		return update*10/100;
	}

	@Override
	public String toString() {
		return super.toString()+"LiveCourse [meetingLink=" + meetingLink + ", hours=" + hours + ", total=" + total + ", update=" + update
				+ "]";
	}
	
	
}

public class CourseStore 
{
	public static void main(String[] args) 
	{
		
	}
}



/*
 * Create an abstract class: Course
Fields (private)

title : String

price : double

category : String

Constructor

Parameterized constructor to initialize fields.
Validation:

Title cannot be null or empty

Price must be greater than 0

Category cannot be null or empty

Abstract Methods

1️⃣ applyDiscount(double percentage) → void
2️⃣ calculateCertificateFee() → double

Other Methods

Getter & Setter for price

toString() method to print object details

Create subclass: LiveCourse (extends Course)
Fields

meetingLink : String

hours : double

Rules

Discount allowed: max 20%

Certificate fee: 10% of price

Methods

Override applyDiscount()

If discount >20% → show error

Override calculateCertificateFee()

Override toString()

Create subclass: RecordedCourse (extends Course)
Fields

videoCount : int

storageSize : double (in GB)

Rules

Discount allowed: max 40%

Certificate fee: ₹250 (flat)

Methods

Override applyDiscount()

Override calculateCertificateFee()

Override toString()

Create ELC Class: CourseStore (with main method)
Menu to display
Select Course Type:
1. Live Course
2. Recorded Course


Use Scanner + switch-case to take user input and create objects.

🟦 TEST CASES (SAME STYLE AS YOUR ORIGINAL PRODUCT QUESTION)
TEST CASE 1 – Valid Input (Live Course)
Input
Select Course Type:
1. Live Course
2. Recorded Course
1
Enter Course Title :Java Masterclass Live
Enter Course Price :5000
Enter Course Category :Programming
Enter Meeting Link :zoom.com/java123
Enter Course Hours :30
Enter Discount % :
15

Output
Live Course :
Title: Java Masterclass Live
Category: Programming
Price RS: 5000.0
Meeting Link: zoom.com/java123
Hours: 30.0
Discount applied :750.0
New Price :4250.0
Certificate Fee RS :425.0

TEST CASE 2 – Valid Input (Recorded Course)
Input
Select Course Type:
1. Live Course
2. Recorded Course
2
Enter Course Title :Python Recorded Bootcamp
Enter Course Price :2000
Enter Course Category :Programming
Enter Video Count :50
Enter Storage Size (GB) :15
Enter Discount % :
30

Output
Recorded Course :
Title: Python Recorded Bootcamp
Category: Programming
Price RS: 2000.0
Video Count: 50
Storage Size: 15.0 GB
Discount applied :600.0
New Price :1400.0
Certificate Fee RS :250.0

🟥 INPUT VALIDATION TEST CASES
TEST CASE 3 – Invalid Title
Input
Select Course Type:
1. Live Course
2. Recorded Course
1
Enter Course Title :null
Enter Course Price :4000
Enter Course Category :Programming
Enter Meeting Link :zoom.com
Enter Course Hours :20

Output
Title cannot be empty or null.

TEST CASE 4 – Invalid Price
Input
Select Course Type:
1. Live Course
2. Recorded Course
2
Enter Course Title :React Bootcamp
Enter Course Price :-500
Enter Course Category :Web
Enter Video Count :30
Enter Storage Size :10

Output
Price must be greater than zero.

TEST CASE 5 – Invalid Category
Input
Select Course Type:
1. Live Course
2. Recorded Course
1
Enter Course Title :Data Science Live
Enter Course Price :6000
Enter Course Category :null
Enter Meeting Link :zoom.com/ds
Enter Course Hours :40

Output
Category cannot be empty or null.
*/
