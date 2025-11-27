package com.deep.command_line_argument;

public class ConvertCesiusToFahrenheit {
	public static void main(String[] args) {
		int celsius = Integer.parseInt(args[0]);
		float fahrenheit = 9*celsius/5.0f+32.0f;
		System.out.println("Fahrenheit = "+fahrenheit);
	}

}
