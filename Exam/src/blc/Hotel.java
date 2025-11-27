package blc;

public class Hotel 
{
	public static double calulateTotalAmount(int days, double roomrate) 
	{ 
		double totalAmount = roomrate*days;
		return totalAmount;
	}
	
	public static double calculateDiscountAmount(int days, double totalAmount)
	{
		if(days<=2)
		{
			return totalAmount;
		}
		else if(days<=4)
		{
			return totalAmount-(totalAmount*5/100);
		}
		else if(days<=9)
		{
			return totalAmount-(totalAmount*10/100);
		}
		else
		{
			return totalAmount-(totalAmount*20/100);
		}
	}
}
