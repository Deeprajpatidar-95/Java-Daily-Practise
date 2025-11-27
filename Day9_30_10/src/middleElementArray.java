import java.util.Scanner;

public class middleElementArray 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size of Array :");
		int size = sc.nextInt();
		int arr[] = new int[size];
		
		System.out.println("Enter "+ size +" Element");
		for(int i=0; i<arr.length; i++)
		{
			arr[i] = sc.nextInt();
		}
		
		if(size%2==0)
		{
			int mid1 = arr[(size/2)-1];
			int mid2 = arr[size/2];
			System.out.println("Even "+mid1+" And "+mid2+"");
		}
		else
		{
			int mid  = arr[size/2];
			System.out.println("Odd "+mid);
		}
		sc.close();
	}
}
