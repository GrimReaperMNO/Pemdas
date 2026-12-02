
import java.util.Scanner;

public class NumberOfNegativeNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int negatif = 0;
        while (true) {
            System.out.println("Give a number:");
            String input = scanner.nextLine();
            if (input.isEmpty()) {
                continue;
            }
            int number = Integer.parseInt(input);
            if (number == 0) {
                break;
            }
            if (number < 0) {
                negatif++;
            }
        }
        System.out.println("Number of negative numbers: " + negatif);
        scanner.close();
    }
}
