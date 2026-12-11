package folder;
import java.util.Scanner;

public class Laepyear {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter year to know if it is Laep or not ");
        int year = scanner.nextInt();

        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

        System.out.println(isLeap);
        scanner.close();

    }
}
