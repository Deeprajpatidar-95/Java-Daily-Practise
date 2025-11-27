package com.deep.command_line_argument;

public class AutomorphicNumber {

		public static void main(String[] args) {
			int n = Integer.parseInt(args[0]);
			int sq = n*n;
			int temp = n, mod=1;
			while (temp>0) //0
			{
				mod = mod*10; //100
				temp = temp/10;
			}
			if(sq % mod == n) 
			{
				System.out.println("AutoMorphic number");
			}
			else 
			{
				System.out.println("Not AutoMorphic number");
			}
		}
}
