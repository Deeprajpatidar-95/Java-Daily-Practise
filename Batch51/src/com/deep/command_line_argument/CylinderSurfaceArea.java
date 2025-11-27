package com.deep.command_line_argument;

public class CylinderSurfaceArea {

	public static void main(String[] args) {
		int radius = Integer.parseInt(args[0]);
		int height = Integer.parseInt(args[1]);
		final double PI = Math.PI;
		double totalArea = (2*PI*radius*radius)+(2*PI*radius*height);
		System.out.printf("Total surface area = %.1f",totalArea);
	}

}
