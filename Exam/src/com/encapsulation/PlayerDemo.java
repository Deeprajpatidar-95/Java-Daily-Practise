package com.encapsulation;

import java.util.Scanner;

public class PlayerDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Player Name :");
		String name = sc.nextLine();
		
		System.out.print("Enter Total Runs :");
		int totalRuns = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Balls Faced :");
		int totalBall = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Innings :");
		int innings = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Times Out :");
		int timeOut = Integer.parseInt(sc.nextLine());
		
		Player p1 = new Player(name, totalRuns, totalBall, innings, timeOut);
		p1.display();
		System.out.println("Batting Avg :"+p1.getAvg());
		System.out.printf("Strike Rate : %.2f\n",p1.getStrike());
		System.out.println("Performance : "+p1.getPerformance());
		sc.close();
	}
}

/*
 Create a Java program to demonstrate Encapsulation using a Player class.
The program should calculate the player’s Batting Average and Strike Rate, and categorize their performance based on the strike rate.

All player details must be private and accessible only through public setter and getter methods, demonstrating data hiding.

 Scenario

Every cricket player’s batting data is recorded after several innings.
You have to build a class that takes the following inputs:

Player Name

Total Runs Scored

Total Balls Faced

Total Innings Played

Times Player Got Out

You must calculate:

Batting Average = Total Runs / Times Out

Strike Rate = (Total Runs / Total Balls) × 100

Then categorize the player’s performance:

Strike Rate	Category
≥ 150	Explosive
≥ 100	Good
< 100	Needs Improvement

If Times Out = 0, display "Infinity" as the batting average (don’t use exceptions).

 Formula Reference
Batting Average = totalRuns / timesOut
Strike Rate     = (totalRuns / totalBalls) * 100

 Encapsulation Requirements

All data members must be private.

Use public setter methods to assign values.

Use public getter methods to fetch computed results.

Display all details using the toString() method.

Input Format
-----------------
<playerName> <totalRuns> <totalBalls> <innings> <timesOut>

 Output Format
----------------------
Player Performance Summary:
Player Name : <name>
Total Runs  : <runs>
Balls Faced : <balls>
Innings     : <innings>
Times Out   : <timesOut>
Batting Avg : <average>
Strike Rate : <strikeRate>
Performance : <category>

Examples
Example 1
Input:
Virat 250 150 5 5
Output:
Player Performance Summary:
Player Name : Virat
Total Runs  : 250
Balls Faced : 150
Innings     : 5
Times Out   : 5
Batting Avg : 50.0
Strike Rate : 166.67
Performance : Explosive
 */















