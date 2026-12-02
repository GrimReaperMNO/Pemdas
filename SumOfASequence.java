
import java.util.Scanner;

public class SumOfASequence {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = 0;
        System.out.print("Last number? ");
        int angka = Integer.valueOf(scanner.nextLine());
        for (int i = 0; i <= angka; i++) {
            number = number + i;
        }
        System.out.println("The sum is " + number);
        scanner.close();
    }
}
