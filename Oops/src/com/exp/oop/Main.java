package com.exp.oop;

public class Main {
	/*
	public static void main(String[] args) {
		// instance of the car class

		Car myCar1 = new Car();
		Car myCar2 = new Car();

		System.out.println(myCar1.make);
		System.out.println(myCar1.model);
		System.out.println();
		System.out.println(myCar1.color);
		System.out.println(myCar2.make);
		System.out.println(myCar2.model);

		// invoking hello()- calling in the main method String name ="Bro"; int age =21;
		hello(name, age);

	}

	static void hello(String name, int age) { System.out.println("hello " +name);
		  System.out.println("Age:  " +age);
		 
		  int a = 2; int b = 3; System.out.println(add(a, b));
		  
		  int c = add(a, b); System.out.println("sum:  " + c); }*

	static int add(int a, int b) {
		int c = a + b;
		return c;
	}

	int x = add(1, 2);System.out.println("sum : "+x);

	int y = add(1, 2, 3);System.out.println("sum : "+y);
	}

	// Method overloading
	static int add(int a, int b) {
		System.out.println("Overloaded 1");
		return a + b;
	}

	static int add(int a, int b, int c) {
		System.out.println("Overloaded 2");
		return a + b + c;
	}

	public static void main(String[] args) {
		// Constructor

		Human human1 = new Human("Ric", 65, 86.0);
		Human human2 = new Human("Mic", 56, 68.0);
		human1.drink();

		System.out.println(human2.name);
		System.out.println(human1.age);
		human2.eat();
	}

	public static void main(String[] args) {
		Pizza pizza = new Pizza("thick crust", "tomato", "mozzeralla");
		System.out.println("Here are the ingredients of pizza: ");
		System.out.println(pizza.bread);
		System.out.println(pizza.sauce);
		System.out.println(pizza.topping);
		System.out.println(pizza.cheese);
	}

	public static void main(String[] args) {
		Car car = new Car();
		System.out.println(car.toString());
		System.out.println(car);
	}
	public static void main(String[] args) {
		int[] number = new int[3];
		char[] character = new char[4];
		String[]strings = new String[5];
		
		Food[] refrigerator = new Food[3];
		
		Food food1 = new Food("Pizza");
		Food food2 = new Food("Dal");
		Food food3 = new Food("Rice");
		Food[] refrigerator = {food1,food2,food3};
		
		refrigerator[0] = food1;
		refrigerator[1] = food2;
		refrigerator[2] = food3;
		System.out.println(refrigerator[0].name);
	}
	public static void main(String[] args) {
		Garage garage = new Garage();
		Car car = new Car("BMW ");
		garage.park(car);
		
	}
	
	public static void main(String[] args) {
		//Static modifier - a single copy of variable/methods is created and shared.
		//The class "owns" the static member 
		Friend friend1 = new Friend("Spring");
		Friend friend2 = new Friend("onion");
		System.out.println(Friend.numberOfFriends);
		
		Friend friend3 = new Friend("potato");
		Friend.displayFriend();
	}
	
	public static void main(String[] args) {
		//Inheritance = process where one class acquires, the attribute and methods of another.
		
		Car car = new Car();
		car.go();
		System.out.println(car.doors);
		
		Bicycle bicycle = new Bicycle();
		bicycle.stop();
		System.out.println(bicycle.padals );
	}
	
	public static void main(String[] args) {
		//Method overriding = Declaring a method in subclass.
		// which is already  present innthe parent class.
		Animal animal = new Animal();
		
		Dog dog = new Dog();
		dog.speak();
	}
	
	public static void main(String[] args) {
		// Super - Keyword refers too the superclass(parent) of an object
		//very similar to the "this" keyword
		 
		Hero hero1 = new Hero("Misa", 24, "Fire Power");
		System.out.println(hero1.toString());	
	}
	
	public static void main(String[] args) {
		//Abstract - abstract classes cannot be instantiated, but they can have a subclass
		//abstract methods are declared without an implementation
		//can't create a vehicle object because of abstract method.
		
		//VehicleAbs vehicleabs = new VehicleAbs();
		CarAbs carabs = new CarAbs();
		carabs.go();
	}
	
	public static void main(String[] args) {
		//Encapsulation = attributes of class will be hidden or private,
		//can be accessed only through methods(Getter setter)
		//you should make attributes private if you don't have a reason to make them public/protected
		
		CarEncap car21 = new CarEncap("Skoda", "camaro", 2021);
		System.out.println(car21.getMake());
		
		car21.setYear(2024);
		System.out.println(car21.getYear());
	}*/
	
	public static void main(String[] args) {
		//Coping objects
		CarEncap car1 = new CarEncap("Skoda", "camaro", 2021);
		//CarEncap car2 = new CarEncap("Maruti", "i10", 2011);
		//car2 = car1;
		//car2.copy(car1);
		CarEncap car2 = new CarEncap(car1);
		
		System.out.println(car1);
		System.out.println(car2);
		System.out.println();
		System.out.println(car1.getMake());
		System.out.println(car1.getModel());
		System.out.println(car1.getYear());
		System.out.println();
		System.out.println(car2.getMake());
		System.out.println(car2.getModel());
		System.out.println(car2.getYear());
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
