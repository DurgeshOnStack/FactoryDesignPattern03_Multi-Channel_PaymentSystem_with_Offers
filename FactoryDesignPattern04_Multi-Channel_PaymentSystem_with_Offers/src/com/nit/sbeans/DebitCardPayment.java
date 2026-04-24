package com.nit.sbeans;

import org.springframework.stereotype.Component;

@Component("debit")
public class DebitCardPayment implements Payment {

	@Override
	public String pay(double amount) {
		double discount=5;
		double finalAmount= amount - (amount * discount);
		return "Paid "+finalAmount+" using Debit Card";		
	}

}
