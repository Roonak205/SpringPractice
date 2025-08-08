package com.techkmr.SpringDemo;


public class PhonePay implements PaymentGateway{


	public String ProcessPayment(int Amount) {
	
		return Amount + " Payed Sucessfully using PhonePay";
	}


}
