
import java.util.Scanner;

public class SumOfThreeNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give the first number:");
        int satu = Integer.valueOf(scanner.nextInt());
        System.out.println("Give the second number:");
        int dua = Integer.valueOf(scanner.nextInt());
        System.out.println("Give the third number:");
        int tiga = Integer.valueOf(scanner.nextInt());
        int hasil = satu + dua + tiga;
        System.out.println("The sum of the numbers is " + hasil);
    }
}
