
import java.util.Scanner;

public class SumOfASequenceTheSequel {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("First number? ");
        int awal = Integer.valueOf(scanner.nextLine());
        System.out.print("Last Number? ");
        int akhir = Integer.valueOf(scanner.nextLine());
        int total = 0;
        for (int i = awal; i <= akhir; i++) {
            total += i;
        }
        System.out.println("The sum is " + total);
        scanner.close();
    }
}
