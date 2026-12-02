
import java.util.Scanner;

public class RemainingBalance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter available money: ");
        double money = sc.nextDouble();

        System.out.print("Enter number of products: ");
        int n = sc.nextInt();

        double total = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter product " + i + " price: ");
            total += sc.nextDouble();
        }

        double balance = money - total;

        System.out.println("Total Cost: Rs. " + total);

        if (balance >= 0) {
            System.out.println("Remaining Balance: Rs. " + balance);
        } else {
            System.out.println("Insufficient Money");
            System.out.println("Amount Needed: Rs. " + (-balance));
        }

        sc.close();
    }
}
