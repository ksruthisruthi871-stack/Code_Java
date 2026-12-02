
import java.util.Scanner;

public class RestaurantBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total bill: ");
        double bill = sc.nextDouble();

        System.out.print("Enter number of people: ");
        int people = sc.nextInt();

        if (people > 0) {
            double share = bill / people;
            System.out.println("Each Person Pays: Rs. " + share);
        } else {
            System.out.println("Invalid number of people");
        }

        sc.close();
    }
}
