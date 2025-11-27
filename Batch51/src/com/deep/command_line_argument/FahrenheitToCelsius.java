package com.deep.command_line_argument;

public class FahrenheitToCelsius {

	public static void main(String[] args) {
		int fahrenheit = Integer.parseInt(args[0]);
		float celsius = ((fahrenheit-32f)*5f)/9;
		System.out.printf("Celsius = %.2f",celsius);
	}

}
