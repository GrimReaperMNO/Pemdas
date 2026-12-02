
import java.util.Scanner;

public class FromWhereToWhere {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Where to? ");
        int angka = Integer.valueOf(scanner.nextLine());
        System.out.println("Where from? ");
        int asal = Integer.valueOf(scanner.nextLine());
        for (int i = asal; i <= angka; i++ ) {
            System.out.println(i);
        }
        scanner.close();
    }
}
