
import java.util.Scanner;

public class LargerThanOrEqualTo {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Give the first number:");
        int satu = Integer.valueOf(scan.nextLine());
        System.out.println("Give the second number:");
        int dua = Integer.valueOf(scan.nextLine());
        if (satu > dua) {
            System.out.println("Greater number is: " + satu);
        } else if (dua > satu) {
            System.out.println("Greater number is: " + dua);
        } else if (satu == dua) {
            System.out.println("The numbers are equal!");
        }

    }
}
