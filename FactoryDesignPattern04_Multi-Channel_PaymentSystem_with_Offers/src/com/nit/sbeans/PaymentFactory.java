package com.nit.sbeans;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentFactory {
	@Autowired
	private Map<String, Payment> paymentMap;
	
	public Payment getPayment(String type) {
		Payment payment=paymentMap.get(type.toLowerCase());
		
		if(payment==null) {
			throw new IllegalArgumentException("Invalid Payment Type");
		}
		 return payment;
	}
}
