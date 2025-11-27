import java.util.Scanner;

public class EvenOddArray 
{
	public static void evenOdd(int arr[])
	{
		System.out.println("Even :");
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i]%2==0)
			{
				System.out.println(arr[i] +", ");
			}
		}
		System.out.println("Odd :");
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i]%2!=0)
			{
				System.out.print(arr[i]+" ");
			}
		}
	}
	
	public static void main(String[] args) throws ClassNotFoundException 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size of array :");
		int n = sc.nextInt();
		int arr[] = new int[n];
		
		System.out.println("Enter "+ n +" Element");
		for(int i=0; i<arr.length; i++)
		{
			arr[i] = sc.nextInt();
		}
		
		EvenOddArray.evenOdd(arr);
		sc.close();
		
	      
	}
}
