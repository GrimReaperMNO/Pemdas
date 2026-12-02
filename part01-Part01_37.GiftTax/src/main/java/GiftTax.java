
import java.util.Scanner;

public class GiftTax {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Value of the gift?");
        double hadiah = Double.valueOf(scan.nextLine());
        if (hadiah >= 5000 && hadiah < 25000) {
            hadiah = 100 + (hadiah - 5000) * 0.08;
            System.out.println("Tax: " + hadiah);
        } else if (hadiah >= 25000 && hadiah < 55000) {
            hadiah = 1700 + (hadiah - 25000) * 0.10;
            System.out.println("Tax: " + hadiah);
        } else if (hadiah >= 55000 && hadiah < 200000 ) {
            hadiah = 4700 + (hadiah - 55000) * 0.12;
            System.out.println("Tax: " + hadiah);
        } else if (hadiah >= 200000 && hadiah < 1000000) {
            hadiah = 22100 + (hadiah - 200000) * 0.15;
            System.out.println("Tax: " + hadiah);
        } else if (hadiah >= 1000000) {
            hadiah = 142100  + (hadiah - 1000000) * 0.17;
            System.out.println("Tax: " + hadiah);
        } else {
            System.out.println("No tax!");
        }

    }
}
