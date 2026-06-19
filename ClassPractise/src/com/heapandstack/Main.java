package com.heapandstack;

import java.util.HashMap;

public class Main
{
	public static void main(String[] args) 
	{
		 HashMap<String, Integer> map = new HashMap<>();

	        map.put("Java", 1);
	        map.put("Java", 2);

	        System.out.println(map.get("Java"));
	}
}