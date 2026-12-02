
import java.util.Scanner;

public class Same {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the first string:");
        String satu = String.valueOf(scan.nextLine());
        System.out.println("Enter the second string:");
        String dua = String.valueOf(scan.nextLine());
        if (satu.equals(dua)) {
            System.out.println("Same");
        } else {
            System.out.println("Different");
        }
        scan.close();
    }
}
