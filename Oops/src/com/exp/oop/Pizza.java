package com.exp.oop;

//constructor overloading - same name but different parameters.  
public class Pizza {
	String bread;
	String sauce;
	String cheese;
	String topping;

	Pizza(String bread, String sauce, String cheese, String topping) {
		this.bread = bread;
		this.cheese = cheese;
		this.topping = topping;
		this.sauce = sauce;
	}
	Pizza(String bread, String sauce, String cheese) {
		this.bread = bread;
		this.cheese = cheese;
		this.sauce = sauce;
	}

}
