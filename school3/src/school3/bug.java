import java.util.Scanner;

public class Bug {
    // Constants
    private static final double GROWTH_RATE = 0.05;       // Weekly growth rate (5%)
    private static final double ONE_BUG_VOLUME = 0.002;   // Volume of one roach (cubic feet)

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Step 1: Read house volume
        System.out.print("Enter the total volume of your house (cubic feet): ");
        double houseVolume = input.nextDouble();

        // Step 2: Read starting population
        System.out.print("Enter the initial number of roaches: ");
        int startPopulation = input.nextInt();

        // Step 3: Initialize variables
        int countWeeks = 0;
        double population = startPopulation;
        double totalBugVolume = population * ONE_BUG_VOLUME;

        // Step 4: Loop until house is full
        while (totalBugVolume < houseVolume) {
            population += population * GROWTH_RATE;       // grow population
            totalBugVolume = population * ONE_BUG_VOLUME; // recalc total volume
            countWeeks++;
        }

        // Step 5: Display results
        System.out.println("\n--- Roach Population Report ---");
        System.out.printf("Starting population: %d%n", startPopulation);
        System.out.printf("House volume: %.2f cubic feet%n", houseVolume);
        System.out.printf("Weeks until full: %d%n", countWeeks);
        System.out.printf("Final population: %.0f%n", population);
        System.out.printf("Total roach volume: %.2f cubic feet%n", totalBugVolume);
    }
}