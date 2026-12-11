package folder;
import java.util.Scanner;

public class Day {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Eneter the day");

        int day = scanner.nextInt();

        String a = "hi";
        String b = new String("hi");

        //this will return false b/c string don't have  == 
        System.out.println(a == b);

        // this will return true b/c this is string method of eality
        System.out.println(a.equals(b));

        switch (day) {
            case 1 -> System.out.println("Sunday");
            case 2 -> System.out.println("Monday");
            case 3 -> System.out.println("thusday");
            case 4 -> System.out.println("Wednsday");
            case 5 -> System.out.println("Thursday");
            case 6 -> System.out.println("Friday");
            case 7 -> System.out.println("Saturday");
            default -> System.out.println("Other");
        }

        scanner.close();
    }
}
