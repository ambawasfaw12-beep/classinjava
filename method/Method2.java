package method;

public class Method2 {

    // this will retrun boolean based on the condtion
    static boolean isEven(int n) {

        return n % 2 == 0;
    }

    // this will retunr max number from the two paramets
    static int max(int a, int b) {
        if (a > b) {
            return a;
        }
        return b;
    }

    // this will create error i don't now the error but i have seen it in the boom
    static long factorial(int n) {

        long totalFacorial;

        if (n <= 1) {
            return 1;
        }

        totalFacorial = n * factorial(n - 1);
        return totalFacorial;
    }

    static boolean yearLeap(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    static void printTime(int time) {

        int hour = time / 3600;

        int mdoules = time / 60;
        int minute = mdoules % 60;

        int second = time % 60;

        System.out.println("" + hour + " h " + minute + " m " + second + " s ");

    }

    static String fizzBuzz(int i) {
        if (i % 3 == 0 && i % 5 == 0) {
            return "FizzBuzz";
        } else if (i % 3 == 0) {
            return "Fizz";
        } else if (i % 5 == 0) {
            return "Buzz";
        } else {
            return "" + i;
        }
    }

    public static void main(String[] args) {

         long factorialOf = factorial(21);
        System.out.println(factorialOf);

        // boolean even = isEven(17);
        // System.out.println(even);

        // int maxof = max(10, 20);
        // System.out.println(maxof);

        // boolean isLeapYear = yearLeap(2023);
        // System.out.println(isLeapYear);

        // printTime(3725);

        // String s1 = new String("hi");
        // String s2 = s1;
        // System.out.println(s2 == s1);

        // String[] str = new String[30];

        // for (int i = 0; i < 30; i++) {
        //     str[i] = fizzBuzz(i + 1);
        // }

        // for (String string : str) {
        //     System.out.println(string);
        // }

    }
}