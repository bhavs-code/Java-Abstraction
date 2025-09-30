package com.interfaces;

public class Airtel implements Trai {

	@Override
	public void calling() {
		System.out.println("Calling at 1p/1s");
		
	}

	@Override
	public void data() {
		System.out.println("2G");
		
	}

	@Override
	public void messaging() {
		System.out.println("100 sms");
		
	}

	@Override
	public void recharge() {
		// TODO Auto-generated method stub
		
	}

}
