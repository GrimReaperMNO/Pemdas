
import java.util.Scanner;

public class AbsoluteValue {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int minus = Integer.valueOf(scanner.nextLine());
        if (minus < 0) {
            minus = minus * -1;
            System.out.println(minus);
        } else {
            System.out.println(minus);
        }

        scanner.close();
    }
}
