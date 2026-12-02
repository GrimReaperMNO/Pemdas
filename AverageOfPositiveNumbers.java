import java.util.Scanner;

public class AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int banyak = 0;
        int rata = 0;

        while (true) {
            int angka = Integer.parseInt(scanner.nextLine());
            if (angka == 0) {
                break;
            }

            if (angka > 0) {
                rata += angka;
                banyak++;
            }
        }

        if (banyak == 0) {
            System.out.println("Cannot calculate the average");
        } else {
            double hasil = (double) rata / banyak;
            System.out.println(hasil);
        }
    }
}