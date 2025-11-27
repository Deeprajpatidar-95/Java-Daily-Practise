package com.deep.elc;

import java.util.Scanner;

import com.deep.blc.TwoDigitDifference;

public class ElcMain {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a num : ");
		int num = Integer.parseInt(sc.nextLine());
		System.out.println("Diffrence is : "+TwoDigitDifference.getDiffOfDigit(num));
		sc.close();
	}

}
