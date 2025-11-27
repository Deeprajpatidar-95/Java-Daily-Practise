package blc;


public class Product 
{
	int productId;
	String productName;
	Double productPrice;
	
	public void setProductData(int pid, String  pname, double price)
	{
		
		productId = pid;
		productName = pname;
		productPrice = price;
	}
	
	
	public void getProductData()
	{
		System.out.println("Produtc ID is : "+productId );
		System.out.println("Produtc Name is : "+productName );
		System.out.println("Produtc Price is : "+productPrice );
		
		
		System.out.println("-------------------------------------");
	}
	
}
