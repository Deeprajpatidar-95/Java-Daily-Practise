package com.anonymous_inner_class;

class Super
{
	public void show()
	{
		IO.println("Super class show method..");
	}
}

public class AnonymousInnerClassDemo1
{
	public static void main(String[] args) 
	{
		Super sub = new Super()
		{
			@Override
			public void show()
			{
				IO.println("Anonymous inner class show method....");
			}
		};
		sub.show();
	}
}
