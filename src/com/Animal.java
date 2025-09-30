package com;

public abstract class Animal {
	//we can not create objects for abstract classes
	
	//The constructor is useless as we can't create objects
	public Animal() {
		
	}
	
	public Animal(int a) {
		this();
	}
	
	public void sleeping()
	{
		System.out.println("Sleeping...");
	}
	public abstract void sound();
	public abstract int noOfLegs();
}
