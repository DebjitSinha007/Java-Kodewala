package com.kodewala.inf1;

public class Driver {

	public static void main(String[] args) {
		IDiscount discount = new FlightBooking();
		System.out.println("discount.calculateDiscount(100000, 20) : "+ discount.calculateDiscount(100000, 20));
		
	}

}
