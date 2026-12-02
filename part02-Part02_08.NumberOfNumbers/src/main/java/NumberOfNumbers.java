import java.util.Scanner;

public class NumberOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int angka = 0;
        while (true) {
            System.out.println("Give a number:");
            String input = scanner.nextLine();
            if (input.isEmpty()) {
                continue;
            }
            int number = Integer.parseInt(input);
            if (number == 0) {
                break;
            } else {
                angka++;
            }
        }
        System.out.println("Number of numbers: " + angka);
        scanner.close();
    }
}
