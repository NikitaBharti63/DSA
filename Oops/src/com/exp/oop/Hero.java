package com.exp.oop;

public class Hero extends Person {
	String power;

	// Constructor
	Hero(String name, int age, String power) {
		super(name, age);
		this.power = power;
	}

	@Override
	public String toString() {
		return super.toString() + this.power;
	}
}
