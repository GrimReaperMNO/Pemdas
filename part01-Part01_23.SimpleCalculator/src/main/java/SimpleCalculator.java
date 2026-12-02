
import java.util.Scanner;

public class SimpleCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give the first number:");
        int satu = Integer.valueOf(scanner.nextLine());
        System.out.println("Give the second number:");
        int dua = Integer.valueOf(scanner.nextLine());
        int tambah = satu + dua;
        int kurang = satu - dua;
        int kali = satu * dua;
        double bagi = (double) satu / dua;
        System.out.println(satu + " + " + dua + " = " + tambah);
        System.out.println(satu + " - " + dua + " = " + kurang);
        System.out.println(satu + " * " + dua + " = " + kali);
        System.out.println(satu + " / " + dua + " = " + bagi);
        


    }
}
