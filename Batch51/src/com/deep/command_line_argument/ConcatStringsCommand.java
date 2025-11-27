package com.deep.command_line_argument;

public class ConcatStringsCommand {

	public static void main(String[] args) {
		System.out.print("Concatenated String = ");
		for(int i=0; i<args.length; i++)
		{
			System.out.print(args[i]+' ');
		}
	}

}
