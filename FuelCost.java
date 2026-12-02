
import java.util.Scanner;

public class FuelCost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter distance in km: ");
        double distance = sc.nextDouble();

        System.out.print("Enter mileage (km/l): ");
        double mileage = sc.nextDouble();

        System.out.print("Enter fuel price per litre: ");
        double price = sc.nextDouble();

        double fuel = distance / mileage;
        double cost = fuel * price;

        System.out.println("Fuel Required: " + fuel + " litres");
        System.out.println("Total Fuel Cost: Rs. " + cost);

        sc.close();
    }
}
