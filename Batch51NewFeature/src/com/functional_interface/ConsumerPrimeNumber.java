package com.functional_interface;

import java.util.function.Consumer;

public class ConsumerPrimeNumber 
{
	void main()
	{		
		int num  = Integer.parseInt(IO.readln("Enter a number : "));
		
		int arr[] = new int[num];
		
		for(int i=0; i<num; i++)
		{
			arr[i] = Integer.parseInt(IO.readln("Enter "+(i+1)+" number :"));
		}
		
		Consumer<int[]> prime = (num1) ->
		{
			IO.print("Prime numbes are: ");
			
			for(int i=0; i<num1.length; i++)
			{
				int n = num1[i];
				if(n>1)
				{
					boolean isPrime = true;
					
					for(int j=2; j<n; j++)
					{
						if(n%j==0)
						{
							isPrime = false;
							break;
						}
					}
					if(isPrime)
					{
						IO.print(n+" ");
					}
				}
			}
		};
		prime.accept(arr);
	}
}
