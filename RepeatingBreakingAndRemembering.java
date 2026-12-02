
import java.util.Scanner;

public class RepeatingBreakingAndRemembering {

    public static void main(String[] args) {
        System.out.println("Give numbers:");
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        int isi;
        int banyak = 0;
        int odd = 0;
        int even = 0;
        while (true) {
            isi = Integer.parseInt(scanner.nextLine());
            if (isi == -1) {
                break;
            }
            if (isi % 2 == 0) {
                even++;
            } else {
                odd++;
            }
            banyak++;
            sum += isi;

        }
        double average = (double) sum/banyak;
        System.out.println("Thx! Bye!");
        System.out.println("Sum: " + sum);
        System.out.println("Numbers: " + banyak);
        System.out.println("Average: " + average);
        System.out.println("Even : " + even);
        System.out.println("Odd: " + odd);
        scanner.close();
    }
}
