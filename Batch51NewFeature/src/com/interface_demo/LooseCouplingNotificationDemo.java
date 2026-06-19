package com.interface_demo;

interface NotificationHub
{
	void sendAlert();
	void sendReport();
}

class EmailNotification implements NotificationHub
{

	@Override
	public void sendAlert() 
	{
		IO.println("Email Alert Sent");
	}

	@Override
	public void sendReport() 
	{
		IO.println("Email Report Generated");
	}
	
}

class SMSNotification implements NotificationHub
{

	@Override
	public void sendAlert() 
	{
		IO.println("SMS Alert Sent");
	}

	@Override
	public void sendReport()
	{
		IO.println("SMS Report Generated");
	}
}


public class LooseCouplingNotificationDemo 
{
	public static void main(String[] args) 
	{		
		String choice = IO.readln("Enter you choice :").toLowerCase();
		NotificationHub hub = null;
		
		switch(choice)
		{
		  case "email" ->
		  {
			hub  = new EmailNotification();
	      }
		  case "sms" ->
		  {
			hub = new SMSNotification();
	      }
		  default -> 
		  {
			IO.println("Invalid");
			return;
		   }
	    }
		processNotification(hub);
     }

	public static void processNotification(NotificationHub hub)
	{
		hub.sendAlert();
		hub.sendReport();
	}
}

/*
 * Create a Java program to demonstrate loose coupling and polymorphism using an  interface and its implementing classes.

You must define an interface NotificationHub that contains two abstract methods:
sendAlert() and sendReport().


Create two classes that implement this interface:
EmailNotification
SMSNotification

Each class must provide its own version of alert and report messages.

In the ELC class, write a static polymorphic method named:

"processNotification"

This method should call the two interface methods (sendAlert() and sendReport())
based on the object passed.

This proves loose coupling because the method works with any class implementing the
interface.

In the main method:

Take user input (email or sms)

Create the corresponding object

Pass it to the static polymorphic method

The correct class methods must execute based on the object provided

This demonstrates how polymorphism removes direct dependency on specific classes and enables loose coupling.

User must enter either "email" or "sms" All printing must happen from inside implemented methods, not main Static method 
must accept interface reference only No direct object-specificmethod should be called from main


Sample Input: email

Sample Output: Email Alert Sent Email Report Generated

Explanation: Polymorphism allows the static method to work with any object that implements NotificationHub.
calls SMSs alert & report.
 */



