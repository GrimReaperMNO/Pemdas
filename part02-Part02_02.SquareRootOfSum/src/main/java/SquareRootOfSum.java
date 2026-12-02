
import java.util.Scanner;

public class SquareRootOfSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int angka = Integer.valueOf(scanner.nextLine());
        int angka2 = Integer.valueOf(scanner.nextLine());
        int jumlah = angka + angka2;
        int hasil = (int) Math.sqrt(jumlah);
        System.out.println(hasil);
        scanner.close();
    } 
}
