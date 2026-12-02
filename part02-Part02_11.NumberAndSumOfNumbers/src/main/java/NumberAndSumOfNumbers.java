
import java.util.Scanner;

public class NumberAndSumOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int total = 0;
        int number = 0;
        while (true) {
            System.out.println("Give a number:");
            String input = scanner.nextLine();
            if (input.isEmpty()) {
                continue;
            }
            int angka = Integer.parseInt(input);
            if (angka == 0) {
                break;
            }
            total += angka;
            number++;
        }
        System.out.println("Number of numbers: " + number);
        System.out.println("Sum of the numbers: " + total);
        scanner.close();
    }
}
