package com.bi_consumer;

import java.util.function.BiConsumer;

public class BiConsumerDemo1 
{
	 public static void main(String[] args) 
	 {
		 BiConsumer<Integer,String> updateVariable = (num, str) ->
		 {
			 num = num*2;
			 str = str.toUpperCase();
			 IO.println("Updates values :"+num+" : "+str);
		 };
		 
		 int number = 15;
		 String text = "Deep";
		 updateVariable.accept(number, text);
		 IO.println("Original values "+number+" : "+text);
	 }
}
