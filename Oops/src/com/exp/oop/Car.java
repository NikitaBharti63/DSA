package com.exp.oop;

public class Car extends Vehicle {
/*
  String make = "chevolet";
  String color = "Red";
  String model = "skoda";
  int year = 2020;
  
  
  @Override
public String toString() {
	return "Car [make=" + make + ", model=" + model + ", year=" + year + ", color=" + color + "]";
}

    void drive() {
	  System.out.println("You drive the car");
  }
  void brake() {
	  System.out.println("You step on break");
	}
  
  public String toSting() {
	  String myString =make +"\n"+model+"\n"+year+color;
	  return myString;
	  
	  return make +"\n"+model+"\n"+color+"\n"+year;
	  
	  
  }*/
	String name;
	Car(String name) {
		this.name = name;
	}
	int wheels = 4;
	int doors = 4;

}
