
package eedu.lide.css.java;
import java.util.Scanner;

public class Bug {

	public static final double ONE_BUG_VOLUME = 0.002;
	public static final double GROWTH_RATE = 0.95;

	public static void main(String[] args) {

		Scanner input = new Scanner(System.in);

		System.out.print("Enter the total volume of your house in cubic feet: ");
		double houseVolume = input.nextDouble();

		System.out.print("Enter starting roach population: ");
		int startPopulation = input.nextInt();


		int population = startPopulation;

		double totalBugVolume = population * ONE_BUG_VOLUME;

		int countWeeks = 0;
		int newBugs = (int)(population * GROWTH_RATE);
		double newBugVolume = newBugs * ONE_BUG_VOLUME;
		while (totalBugVolume < houseVolume) {



			population = population + newBugs;
			totalBugVolume = totalBugVolume + newBugVolume;
			countWeeks++;
		}

		System.out.println("\n--- Roach Population Report ---");
		System.out.println("Starting population: " + startPopulation);
		System.out.println("House volume: " + houseVolume);
		System.out.println("Weeks passed: " + countWeeks);
		System.out.println("Final population: " + population);
		System.out.println("Total bug volume: " + totalBugVolume);

		input.close();
	}
}