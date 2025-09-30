package com.interfaces;

public class Test {
	int a=0;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("......Airtel packages...");
		System.out.println();
		Airtel airtel = new Airtel();
		airtel.calling();
		airtel.data();
		airtel.messaging();
		airtel.recharge();
		System.out.println();
		System.out.println("......Jio packages...");
		System.out.println();
		Jio jio = new Jio();
		jio.calling();
		jio.data();
		jio.messaging();
		jio.recharge();
		int res = 0;
		for(int i=1;i<=100;i++) {
			if(i%2 !=0)continue;
			res +=i;
		}
		System.out.println(res);
		hi(10);

	}
	
	static void hi(int a) {
		a =20;
		System.out.println("Hi");
	}

}
