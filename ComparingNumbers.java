
import java.util.Scanner;

public class ComparingNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int satu = Integer.valueOf(scanner.nextLine());
        int dua  = Integer.valueOf(scanner.nextLine());
        if (satu > dua) {
            System.out.println(satu + " is greater than " + dua + ".");
        } else if (satu < dua) {
            System.out.println(satu + " is smaller than " + dua + ".");
        } else {
            System.out.println(satu + " is equal to " + dua + ".");
        }
        scanner.close();
    }
}
