

public class FromParameterToOne {
    public static void printFromNumberToOne(int number) {
        int i = number;
        while (i <= number && i > 0) {
            System.out.println(i);
            i--;
        }
    }

    public static void main(String[] args) {
        printFromNumberToOne(5);
    }

}
