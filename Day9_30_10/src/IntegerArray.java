import java.util.Arrays;
import java.util.Scanner;

public class IntegerArray
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size of Array ");
		int n = sc.nextInt();
		int arr[] = new int[n];
		
		System.out.println("Enter "+ n +" Element" );
		for(int i=0; i<arr.length; i++)
		{
			arr[i] = sc.nextInt();
		}
		System.out.println(Arrays.toString(arr));
		sc.close();
	}
}
