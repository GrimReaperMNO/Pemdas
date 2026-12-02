
import java.util.Scanner;

public class AverageOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int kumpulan = 0;
        int banyak = 0;
        while (true) {
            System.out.println("Give a number:");
            int angka = Integer.parseInt(scanner.nextLine());
            if (angka == 0) {
                break;
            }
            
            kumpulan += angka;
            banyak++;

        }
        if (banyak == 0) {
            System.out.println("denied");
        } else {
            double hasil = (double) kumpulan / banyak;
            System.out.println("Average of the numbers: " + hasil );
        }
        scanner.close();
    }
}
