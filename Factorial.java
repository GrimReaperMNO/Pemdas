
import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int total = 1;
        System.out.print("Give a number: ");
        int angka = Integer.valueOf(scanner.nextLine());
        for (int i = 1; i <= angka; i++) {
            total *= i;
        }
        System.out.println(total);
        scanner.close();
    }
}
