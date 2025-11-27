package basic.arithmetic;

import java.util.Scanner;

public class FahrenheitToCelsius {

	public static void main(String[] args) {
//		int fahrenheit = Integer.parseInt(args[0]);
//		int celsius = ((fahrenheit - 32) * 5) / 9;
//		System.out.println("Celsius is :"+celsius);
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a fahrenheit : ");
		int fah = Integer.parseInt(sc.nextLine());
		int celsius = ((fah-32)*5)/9;
//		int celsius = ((cel*9/5)+32);
		System.out.println("Celsic is : "+celsius);
		sc.close();
	}

}
