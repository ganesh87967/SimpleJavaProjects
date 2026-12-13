package simpleJavaProjects;

import java.util.Random;

public class RollingDice {

	public static void main(String[] args) {
		Random dice= new Random();
		int a= dice.nextInt(6)+ 1;
		System.out.print("your number is :" + a);


	}

}
