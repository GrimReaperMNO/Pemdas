
import java.util.Scanner;

public class DifferentTypesOfInput {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Give a string:");
        String kata = String.valueOf(scan.nextLine());
        System.out.println("Give an integer:");
        int bulat = Integer.valueOf(scan.nextLine());
        System.out.println("Give a double:");
        double desimal = Double.valueOf(scan.nextLine());
        System.out.println("Give a boolean:");
        boolean cek = Boolean.valueOf(scan.nextLine());
        System.out.println("You gave the string " + kata);
        System.out.println("You gave the integer " + bulat);
        System.out.println("You gave the double " + desimal);
        System.out.println("You gave the boolean " + cek);

    }
}
