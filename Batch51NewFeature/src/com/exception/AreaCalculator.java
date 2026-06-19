package com.exception;

public class AreaCalculator 
{
	void main()
	{ 
		int length = Integer.parseInt(IO.readln("Enter lenght of rectangle : "));
		int breadth = Integer.parseInt(IO.readln("Enter width of rectangle : "));
		
		try
		{
			 double area = calulateArea(length, breadth);
			IO.println("Area of rectangle with length "+length+" and width"+breadth+" is: "+area);
			
		}
		catch(IllegalArgumentException e)
		{
			IO.println("Error: Length and width must be > 0.");
		}
	}
	
	public static double calulateArea(double a, double b)
	{
			if(a<0 || b<0)
			{
				throw new IllegalArgumentException("Error: Length and width must be > 0"); 
			}
			else
			{
				return a*b;
			}
	}
}


/*
 * Rectangle Area Calculation with Exception Handling

Objective:
Design and implement a Java program to calculate the area of a rectangle. 
The program should incorporate exception handling to validate user input and throw an IllegalArgumentException when invalid dimensions are provided.

Instructions:
-------------

-> Create a class named AreaCalculator:

-> Implement a static method calculateArea :
   Takes two integer parameters: length and width.
   Access Modifier : public
   Non-Access Modifier : static
   return type : double
   parameters : double, double

-> Calculates the area using the formula length * width.
   Throw an IllegalArgumentException if either length or width is less than zero.

-> Implement the main method:
   Inside the main method, use a Scanner object to read input from the user.
   Prompt the user to enter the length and width of the rectangle.

-> Call the calculateArea method within a try-catch block to handle any IllegalArgumentException.
   Print the area of the rectangle if dimensions are valid; otherwise, print an error message.


TEST CASE 1 :
-------------
Input:
Enter length of rectangle: 5
Enter width of rectangle: 4

Output:
Area of rectangle with length 5 and width 4 is: 20.0


TEST CASE 2 :
-------------
Input:
Enter length of rectangle: -5
Enter width of rectangle: 4

Output:
Error: Length and width must be > 0.


TEST CASE 3 :
-------------
Input:
Enter length of rectangle: 5
Enter width of rectangle: 0

Output:
Error: Length and width must be > 0.
*/

