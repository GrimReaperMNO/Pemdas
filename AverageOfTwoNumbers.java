
import java.util.Scanner;

public class AverageOfTwoNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give the first number:");
        int satu = Integer.valueOf(scanner.nextLine());
        System.out.println("Give the second number:");
        int dua = Integer.valueOf(scanner.nextLine());
        double hasil = (double) (satu + dua) / 2 ;
        System.out.println("The average is " + hasil);

    }
}
