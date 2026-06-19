package com.objects_class_methods;

import com.equals.Test;

class Demo
{
}

public class GetClassDemo1 
{
	public static void main(String[] args) 
	{
		Demo d1 = new Demo();
		IO.println(d1.getClass());  //class com.objects_class_methods.Demo
		
		Test t1 = new Test();
		Class cls = t1.getClass();
		String fqn = cls.getName();
		IO.println(fqn); //com.equals.Test
	}
}
