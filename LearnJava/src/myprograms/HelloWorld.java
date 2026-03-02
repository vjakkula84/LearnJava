package myprograms;

public class HelloWorld {

	// Variable

	static String fullName = "Vijay";

	// Method

	public void jump() {

		System.out.println(fullName);
		System.out.println("I am Vijay ");
		System.out.println("I am Jakkula");
		VijayJump();
		 sleep();
	}

	public static void VijayJump() {

		System.out.println("Vijay Jump");

	}

	public static void main(String[] args) {

		System.out.println("I am Kumar");

		HelloWorld hworld = new HelloWorld();
		hworld.jump();

	}

	public static void sleep() {
		System.out.println("I am sleeping");

	}
}
