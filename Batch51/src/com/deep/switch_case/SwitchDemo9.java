package com.deep.switch_case;

public class SwitchDemo9 
{

	public static void main(String[] args) 
	{
		byte b = 127;
		switch(b)
		{
		case 127 -> System.out.println("Yes Working");
//		case 128 -> System.out.println("Not working"); //out of the range
		}

	}

}
