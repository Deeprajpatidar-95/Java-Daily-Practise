package com.encapsulation;

public class Player 
{ 
	private String name;
	private int totalRuns;
	private int totalBall;
	private int innings;
	private int timeOut;
	
	
	public Player(String name, int totalRuns, int totalBall, int innings, int timeOut) 
	{
		super();
		this.name = name;
		this.totalRuns = totalRuns;
		this.totalBall = totalBall;
		this.innings = innings;
		this.timeOut = timeOut;
	}
	
	public double getStrike()
	{
		return (double)totalRuns/totalBall*100;
	}
	
	public double getAvg()
	{
		return totalRuns/timeOut;
	}
	
	public String getPerformance()
	{
		double strikeRate = getStrike();
		if(strikeRate>=150)
		{
			return "Explosive";
		}
		else if(strikeRate>=100)
		{
			return "Good";
		}
		else
		{
			return "Need Improvement";
		}
	}
	
	public void display()
	{
		System.out.println("Player Performance Summary:");
		System.out.println("Player Name : "+name);
		System.out.println("Total Runs : "+totalRuns);
		System.out.println("Balls Faced : "+totalBall);
		System.out.println("Innings : "+innings);
		System.out.println("Times Out : "+timeOut);
	}
	
}
