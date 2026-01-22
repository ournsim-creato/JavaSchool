package edu.life.css.java;
import java.util.Scanner;
public class Test {
	enum Days { SUN, MON, TUE, WED, THU, FRI, SAT };// Define an enumeration for days of the week

	public static void main(String args[]){
		Days a;// Variable to store user's favorite day
		System.out.println("What's your favorite day? ");
		Scanner keyboard = new Scanner(System.in);
		a = Days.valueOf(keyboard.next());
		System.out.println("Your favorite day is " + a);
	}
}