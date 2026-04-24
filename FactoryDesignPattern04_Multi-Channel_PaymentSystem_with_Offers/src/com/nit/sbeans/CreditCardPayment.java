package com.nit.sbeans;

import org.springframework.stereotype.Component;

@Component("credit")
public class CreditCardPayment implements Payment {

	@Override
	public String pay(double amount) {
		double discount=10;
		double finalAmount= amount - (amount * discount);
		return "Paid "+finalAmount+" using Credit Card";
	}

}
