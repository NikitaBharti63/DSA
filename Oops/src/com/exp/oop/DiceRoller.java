package com.exp.oop;

import java.util.Random;

 
public class DiceRoller {
	//Global variable
	int number =0;
	Random random;
	
	DiceRoller(){
		Random random = new Random();
		//int number =0;
		roll(random, number);
	}
	
	void roll(Random random, int number) {
		number = random.nextInt(6)+1;
		System.out.print(number);
		
		
	}
}
