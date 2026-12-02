
import java.util.Scanner;

public class GradesAndPoints {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Give points [0-100]:");
        int nilai = Integer.valueOf(scan.nextLine());
        if (nilai < 0) {
            System.out.println("Grade: impossible!");
        } else if (nilai > 100) {
            System.out.println("Grade: incredible!");
        } else if (nilai >= 90) {
            System.out.println("Grade: 5");
        } else if (nilai >= 80) {
            System.out.println("Grade: 4");
        } else if (nilai >= 70) {
            System.out.println("Grade: 3");
        } else if (nilai >= 60) {
            System.out.println("Grade: 2");
        } else if (nilai >= 50) {
            System.out.println("Grade: 1");
        } else {
            System.out.println("Grade: failed");
        }
    }
}
