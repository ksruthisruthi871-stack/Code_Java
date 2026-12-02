
import java.util.Scanner;

public class Attendance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter classes attended: ");
        int attended = sc.nextInt();

        System.out.print("Enter total classes conducted: ");
        int total = sc.nextInt();

        if (total > 0 && attended >= 0 && attended <= total) {
            double percentage = (attended * 100.0) / total;

            System.out.println("Attendance: " + percentage + "%");
        } else {
            System.out.println("Invalid attendance details");
        }

        sc.close();
    }
}
