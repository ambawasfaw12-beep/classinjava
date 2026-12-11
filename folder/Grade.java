package folder;
import java.util.Scanner;

public class Grade {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Enter the grade that u got ");
		int grade = scanner.nextInt();

		// this will give gader base on the input but when we try 150 it give a and -5 i
		// sotp exuting

		// if (grade >= 90) {
		// System.out.println('A');
		// } else if (grade >= 80) {
		// System.out.println('B');
		// } else if (grade >= 70) {
		// System.out.println("c");
		// } else if (grade >= 60) {
		// System.out.println('D');
		// }

		// improved version

		if (grade >= 90 && grade <= 100) {
			System.out.println('A');
		} else if (grade >= 80 && grade < 90) {
			System.out.println('B');
		} else if (grade >= 70 && grade < 80) {
			System.out.println('C');
		} else if (grade >= 60 && grade < 70) {
			System.out.println('D');
		} else if (grade < 60 && grade >= 0) {
			System.out.println('F');
		} else {
			System.out.println("invlaid input");
		}

		scanner.close();

	}
}