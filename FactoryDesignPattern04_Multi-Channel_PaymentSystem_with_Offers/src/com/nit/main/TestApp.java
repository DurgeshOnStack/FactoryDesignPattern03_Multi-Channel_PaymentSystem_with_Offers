package com.nit.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.config.AppConfig;
import com.nit.sbeans.Payment;
import com.nit.sbeans.PaymentFactory;

public class TestApp {
public static void main(String[] args) {
	AnnotationConfigApplicationContext ctx= new AnnotationConfigApplicationContext(AppConfig.class);
	
	PaymentFactory paymentFactory =ctx.getBean(PaymentFactory.class);
	try {
		Payment payment=paymentFactory.getPayment("upi");
		System.out.println(payment.pay(50000));
	}
	catch (Exception e) {
		System.out.println(e.getMessage());
	}
}
}
