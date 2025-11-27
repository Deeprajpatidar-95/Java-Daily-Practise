package com.deep.elc;

import java.util.Scanner;

import com.deep.blc.NextMultipleOfHundread;

public class FindNextMultiple {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a num : ");
		int num = Integer.parseInt(sc.nextLine());
		System.out.println("Next Multiple is : "+NextMultipleOfHundread.getNextMultipleOfHundread(num));
		sc.close();
	}

}
