import java.util.Scanner;

/**
 * Write a description of class RickshawFare here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class RickshawFare {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter distance traveled (in km): ");
        double distance = input.nextDouble();
        System.out.print("Enter travel time (in minutes): ");
        int time = input.nextInt();
        System.out.print("Is the customer local? (yes/no): ");
        String LocalInput = input.next();
        boolean Local = LocalInput.equalsIgnoreCase("yes");

        System.out.print("Is the travel during night? (yes/no): ");
        String isNightInput = input.next();
        boolean isNight = isNightInput.equalsIgnoreCase("yes");

        // Fare calculation rules
        double baseFare = 50; // base fare in Rupees
        double perKm = 20; // charge per km
        double perMinute = 2; // charge per minute
        double totalFare = baseFare + (distance * perKm) + (time * perMinute);

        // Discount for locals
        totalFare = Local ? totalFare * 0.90 : totalFare; // 10% discount

        // Night surcharge
        totalFare = isNight ? totalFare * 1.20 : totalFare; // 20% extra

        // Display final result in Nepali currency format
        System.out.println("Final Rickshaw Fare: Rs. " + totalFare);

    }
}