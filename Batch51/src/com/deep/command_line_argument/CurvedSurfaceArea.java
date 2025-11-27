package com.deep.command_line_argument;

public class CurvedSurfaceArea {

	public static void main(String[] args) {
		int curved = Integer.parseInt(args[0]);
		if(curved<0)
		{
			System.out.println("Invalid Input");
		}
		else 
		{
			int curvedSurface = 6*curved*curved;
			System.out.println("Curved Surface Area = "+curvedSurface);
		}

	}

}
