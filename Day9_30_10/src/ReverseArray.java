import java.util.Scanner;

public class ReverseArray
{
	public static void reveseArray(int arr[])
	{
		for(int i=arr.length-1; i>=0; i--)
		{
			System.out.println(arr[i]+ " ");
		}
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size of array :");
		int size = sc.nextInt();
		int arr[] = new int[size];
		
		System.out.println("Enter " + size +" Element");
		for(int i=0; i<arr.length; i++)
		{
			arr[i] = sc.nextInt();
		}
		ReverseArray.reveseArray(arr);
		sc.close();
	}
}
