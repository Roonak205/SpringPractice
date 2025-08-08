package com.techkmr.SpringDemo;

public class Paytm implements PaymentGateway {

	public String ProcessPayment(int Amount) {
		return Amount + " payed sucessfully using Paytm";
	}
 
}
