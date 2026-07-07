package com.exp.oop;

public class CarEncap {
	private String make;
	private String model;
	private int year;
	
	CarEncap(String make, String model, int year){
		this.make = make;
		this.model = model;
		this.year = year;
	}
	CarEncap(CarEncap x){
		this.copy(x);
	}

	public String getMake() {
		return make;
	}

	public void setMake(String make) {
		this.make = make;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public int getYear() {
		return year;
	}
	
	public void copy(CarEncap x) {
		this.setMake(x.getMake());
		this.setModel(x.getModel());
		this.setYear(x.getYear());
		
	}

	public void setYear(int year) {
		this.year = year;
	}

}
