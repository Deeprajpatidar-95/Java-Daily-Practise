package com.static_method;

//com.static_method_Interface me he CalculateDemo name se

public interface Calculate
{
	static double doSum(int x, int y)
	{
		return (x+y);
	}
	
	static double getCube(int num)
	{
		return (num*num*num);
	}
}
