package com.objects_class_methods;

public class HaseCodeDemo2 
{
	public static void main(String[] args) 
	{
		Integer i = 65;
		String s = "A";
		
		IO.println(i.hashCode());
		IO.println(s.hashCode());
		
		String s1 = "java";
		String s2  = new String("java");
		IO.println(s1==s2);
		IO.println(s1.equals(s2));
		IO.println(s1.hashCode());
		IO.println(s2.hashCode());
	}
}
