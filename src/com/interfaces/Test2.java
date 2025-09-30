package com.interfaces;

public class Test2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		VI vi = new VI();
		
		System.out.println(vi.number());
		
		Sim sim = new Uninor(); // Parent class holding child object
		
		System.out.println(sim.number()); // we will get value from Uninor
		
		System.out.println(sim.a); // variables we will get from parent ineterface
		

	}

}
