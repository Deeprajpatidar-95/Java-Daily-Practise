
import java.util.Scanner;

public class FirstLastElement 
{
	public static void main(String[] args) 
	{
		Scanner sc =  new Scanner(System.in);
		System.out.println("Enter Size of Array :");
		int n = sc.nextInt();
		int arr[] = new int[n];
		
		System.out.println("Enter "+ n +" Element");
		for(int i=0; i<arr.length; i++)
		{
			arr[i] = sc.nextInt();
		}
		
		int sum = arr[0]+arr[n-1];
		System.out.println("First And Last Digit Of Array Sum :"+sum);
		sc.close();
	}
}
