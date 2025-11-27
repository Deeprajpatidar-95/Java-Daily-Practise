package com.scenario_based;

public class CardOnOffer 
{
	public static CardType getOffredCard(Customer obj)
	{
		int creditPoint = obj.getCreditPoint();
		if(creditPoint>=100 && creditPoint<=500)
		{
			return new CardType(obj, "Silver");
		}
		else if(creditPoint>500 && creditPoint<=1000)
		{
			return new CardType(obj, "Gold");
		}
		else if(creditPoint>1000)
		{
			return new CardType(obj, "Platinum");
		}
		else
		{
			return new CardType(obj, "EMI");
		}
	}
}
