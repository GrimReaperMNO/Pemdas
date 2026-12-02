
import java.util.Scanner;

public class MultiplicationFormula {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give the first number:");
        int satu = Integer.valueOf(scanner.nextLine());
        System.out.println("Give the second number:");
        int dua = Integer.valueOf(scanner.nextLine());
        int hasil = satu * dua;
        System.out.println(satu + " * " + dua + " = " + hasil);

    }
}