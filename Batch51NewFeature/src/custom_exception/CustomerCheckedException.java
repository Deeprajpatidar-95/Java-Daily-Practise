package custom_exception;

class InvalidAgeException extends Exception
{
	private static final long serialVersionUID = 1L;
	
	public InvalidAgeException()
	{
		
	}
	
	public InvalidAgeException(String errorMessage)
	{
		super(errorMessage);
	}
}

public class CustomerCheckedException 
{
	void main()
	{
		try
		{
			IO.println("Enter your age : ");
			int age = Integer.parseInt(IO.readln());
			validateAge(age);
		}
		catch(InvalidAgeException e)
		{
			IO.println(e);
			IO.println(e.getMessage());
			e.printStackTrace();
		}
	}
	
	public void validateAge(int age) throws InvalidAgeException
	{
		if(age<18)
		{
			throw new InvalidAgeException("Age is Invalid");
		}
		else
		{
			IO.println("You can go for a Movie");
		}
	}
}


/*
 * Same upar vala code checked se unchecked me convert kra he
 * //Unchecked Exception
class InvalidAgeException extends RuntimeException
{
 private static final long serialVersionUID = 1L;

 public InvalidAgeException()
 {
     super();
 }

 public InvalidAgeException(String errorMessage)
 {
     super(errorMessage);
 }
}

public class CustomerUncheckedException
{
 public static void main(String[] args)
 {
     try
     {
         IO.println("Enter your age : ");
         int age = Integer.parseInt(IO.readln());
         
         CustomerUncheckedException obj = new CustomerUncheckedException();
         obj.validateAge(age);
     }
     catch (InvalidAgeException e)
     {
         IO.println(e);
         IO.println(e.getMessage());
         e.printStackTrace();
     }
 }

 // No throws needed for Unchecked Exception
 public  void validateAge(int age)
 {
     if (age < 18)
     {
         throw new InvalidAgeException("Age is Invalid");
     }
     else
     {
         IO.println("You can go for a Movie");
     }
 }
}

 */





