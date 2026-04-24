package com.nit.sbeans;

import org.springframework.stereotype.Component;

@Component("upi")
public class UPIPayment implements Payment {

	@Override
	public String pay(double amount) {
		double discount=15;
		double finalAmount= amount - (amount * discount);
		return "Paid "+finalAmount+" using UPI ";	
		
	}

}
