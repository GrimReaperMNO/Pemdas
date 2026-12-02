
import java.util.Scanner;

public class OddOrEven {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Give a number:");
        int angka = Integer.valueOf(scan.nextLine());
        if (angka % 2 == 0) {
            System.out.println("Number " + angka + " is even");
        } else {
            System.out.println("Number " + angka + " is odd");
        }
    }
}
