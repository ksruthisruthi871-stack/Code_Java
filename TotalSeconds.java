
import java.util.Scanner;

public class TotalSeconds {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter days: ");
        long days = sc.nextLong();

        System.out.print("Enter hours: ");
        long hours = sc.nextLong();

        System.out.print("Enter minutes: ");
        long minutes = sc.nextLong();

        long seconds = days * 86400 + hours * 3600 + minutes * 60;

        System.out.println("Total Seconds: " + seconds);

        sc.close();
    }
}
